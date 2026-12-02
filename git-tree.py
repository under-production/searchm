import subprocess
import os
import argparse
import fnmatch
from pathlib import Path
from html import escape
from datetime import datetime

# 色付け（Windows でも動く）
try:
    from colorama import init, Fore, Style
    init()
    CYAN = Fore.CYAN
    GREEN = Fore.GREEN
    RESET = Style.RESET_ALL
except ImportError:
    CYAN = ""
    GREEN = ""
    RESET = ""

# 表示対象パターン
DISPLAY_LIST = [
  "*.cs",
  "*.xml",
  "*.xaml",
  "*.h",
  "*.c",
  "*.cpp",
  "*.py",
  "*.ini",
  "*.js",
  "*.json",
  "*.html",
  "*.java",
  ".manifest",
  "Test1.txt",
  "Test2.dat"
]


# Git からファイル一覧取得
def get_git_files():
    output = subprocess.check_output(
        ["git", "ls-files"],
        encoding="utf-8",
        errors="replace"
    )
    return output.splitlines()

# Gitを利用せずファイル一覧取得
def get_all_files():
    files = []
    for root, dirs, fs in os.walk(".", followlinks=False):
        for f in fs:
            path = os.path.join(root, f)
            # "./" を削除して git と同じ形式に揃える
            files.append(path.lstrip("./"))
    return files

# ツリー構造を作成
def build_tree(files):
    tree = {}
    all_files = []

    for file in files:
        all_files.append(file)
        parts = file.split("/")
        current = tree

        for i, part in enumerate(parts):
            if i == len(parts) - 1:
                current.setdefault("__files__", []).append(part)
            else:
                current = current.setdefault(part, {})

    return tree, all_files


# DISPLAY_LIST パターン一致
def match_display(file):

    name = os.path.basename(file)

    for pattern in DISPLAY_LIST:
        if fnmatch.fnmatch(name, pattern):
            return True

    return False


# ツリー表示
def show_tree(node, indent="", output_lines=None, html_lines=None):

    if output_lines is None:
        output_lines = []
    if html_lines is None:
        html_lines = []

    keys = sorted(k for k in node.keys() if k != "__files__")
    files = sorted(node.get("__files__", []))

    items = [(k, "dir") for k in keys] + [(f, "file") for f in files]

    for i, (name, kind) in enumerate(items):

        is_last = (i == len(items) - 1)
        branch = "`-- " if is_last else "|-- "
        next_indent = indent + ("    " if is_last else "|   ")

        line = f"{indent}{branch}{name}"

        line_prefix = escape(indent + branch)
        line_name = escape(name)

        if kind == "dir":

            print(CYAN + line + RESET)
            output_lines.append(line)

            html_lines.append(
                f"<span style='color:white'>{line_prefix}</span>"
                f"<span style='color:cyan'>{line_name}/</span>"
            )

            show_tree(node[name], next_indent, output_lines, html_lines)

        else:

            if match_display(name):
                print(GREEN + line + RESET)

                html_lines.append(
                    f"<span style='color:white'>{line_prefix}</span>"
                    f"<span style='color:green'>{line_name}</span>"
                )

            else:

                print(line)

                html_lines.append(
                    f"<span style='color:white'>{line_prefix}</span>"
                    f"<span style='color:white'>{line_name}</span>"
                )

            output_lines.append(line)

    return output_lines, html_lines


# ファイル内容を表示
def show_file_contents(all_files, output_lines, html_lines, show_code):

    if not show_code:
        return

    for file in all_files:

        if not match_display(file):
            continue

        print("\n\n")
        output_lines.append("\n\n\n")
        html_lines.append("<br><br><br>")

        start_line = f"```{file}"
        print(start_line)

        output_lines.append(start_line)
        html_lines.append(f"<pre class='codeblock'><code>{escape(start_line)}\n")

        if os.path.exists(file):

            with open(file, "r", encoding="utf-8", errors="replace") as f:

                content = f.read()

                print(content)
                output_lines.append(content)
                html_lines.append(escape(content))

                if not content.endswith("\n"):
                    output_lines.append("\n")
                    html_lines.append("\n")

        end_line = "```"

        print(end_line)
        output_lines.append(end_line)
        html_lines.append(f"{escape(end_line)}</code></pre>")


# ファイル名作成
def make_output_filename(base_name):

    timestamp = datetime.now().strftime("%m%d%H%M")
    return f"{base_name}-{timestamp}.txt"


# ヘッダ文字列
def make_header(output_file):

    now = datetime.now().strftime("%Y-%m-%d %H:%M")

    header_lines = [
        f"# File: {output_file}",
        f"# Version: {now}",
        ""
    ]

    return header_lines


# メイン処理
def main():

    parser = argparse.ArgumentParser()

    parser.add_argument("-l", action="store_true", help="Show file contents")
    parser.add_argument("-f", type=str, default="", help="Output to text file")
    parser.add_argument("-w", "--html", type=str, default="", help="Output to HTML file")
    parser.add_argument("-ng", action="store_true", help="Ignore git and scan all files")

    args = parser.parse_args()

    if args.ng:
        files = get_all_files()
    else:
        files = get_git_files()

    tree, all_files = build_tree(files)

    output_filename = ""

    if args.f:
        output_filename = make_output_filename(args.f)

    header_lines = make_header(output_filename if output_filename else "")

    for line in header_lines:
        print(line)

    output_lines, html_lines = show_tree(tree)

    output_lines = header_lines + output_lines
    html_lines = [escape(line) for line in header_lines] + html_lines

    show_file_contents(all_files, output_lines, html_lines, args.l)

    if output_filename:

        with open(output_filename, "w", encoding="utf-8") as f:
            f.write("\n".join(output_lines))

        print(f"\nOutput saved to: {output_filename}")

    if args.html:

        html = """
<html>
<head>
<style>
body {
    background-color: #000;
    color: #fff;
    font-family: monospace;
}
pre {
    white-space: pre;
    line-height: 1.2em;
}
.codeblock {
    background-color: #111;
    padding: 10px;
    border-radius: 5px;
    margin-top: 10px;
}
</style>
</head>
<body>
<pre>
"""

        for line in html_lines:
            html += line + "\n"

        html += "</pre>\n</body></html>"

        with open(args.html, "w", encoding="utf-8") as f:
            f.write(html)

        print(f"\nHTML saved to: {args.html}")


if __name__ == "__main__":
    main()