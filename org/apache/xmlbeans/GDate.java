/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import org.apache.xmlbeans.GDateBuilder;
import org.apache.xmlbeans.GDateSpecification;
import org.apache.xmlbeans.GDurationSpecification;
import org.apache.xmlbeans.XmlCalendar;

public final class GDate
implements GDateSpecification,
Serializable {
    private static final long serialVersionUID = 1L;
    private transient String _canonicalString;
    private transient String _string;
    private int _bits;
    private int _CY;
    private int _M;
    private int _D;
    private int _h;
    private int _m;
    private int _s;
    private BigDecimal _fs;
    private int _tzsign;
    private int _tzh;
    private int _tzm;
    static final BigDecimal _zero;
    static final BigDecimal _one;
    private static final char[] _tensDigit;
    private static final char[] _onesDigit;
    private static final TimeZone GMTZONE;
    private static final TimeZone[] MINUSZONE;
    private static final TimeZone[] PLUSZONE;
    static final /* synthetic */ boolean $assertionsDisabled;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public GDate(CharSequence string) {
        int len;
        int start2;
        block41: {
            start2 = 0;
            for (len = string.length(); len > 0 && GDate.isSpace(string.charAt(len - 1)); --len) {
            }
            while (start2 < len && GDate.isSpace(string.charAt(start2))) {
                ++start2;
            }
            if (len - start2 >= 1 && string.charAt(len - 1) == 'Z') {
                this._bits |= 1;
                --len;
            } else if (len - start2 >= 6 && string.charAt(len - 3) == ':') {
                int tzsign;
                switch (string.charAt(len - 6)) {
                    case '-': {
                        tzsign = -1;
                        break;
                    }
                    case '+': {
                        tzsign = 1;
                        break;
                    }
                    default: {
                        break block41;
                    }
                }
                int tzhour = GDate.twoDigit(string, len - 5);
                int tzminute = GDate.twoDigit(string, len - 2);
                if (tzhour > 14) {
                    throw new IllegalArgumentException("time zone hour must be two digits between -14 and +14");
                }
                if (tzminute > 59) {
                    throw new IllegalArgumentException("time zone minute must be two digits between 00 and 59");
                }
                this._bits |= 1;
                this._tzsign = tzsign;
                this._tzh = tzhour;
                this._tzm = tzminute;
                len -= 6;
            }
        }
        if (start2 < len && (start2 + 2 >= len || string.charAt(start2 + 2) != ':')) {
            char ch;
            boolean negyear = false;
            if (start2 < len && string.charAt(start2) == '-') {
                negyear = true;
                ++start2;
            }
            int value = 0;
            int digits = -start2;
            while (true) {
                char c = ch = start2 < len ? string.charAt(start2) : (char)'\u0000';
                if (!GDate.isDigit(ch)) break;
                value = value * 10 + GDate.digitVal(ch);
                ++start2;
            }
            if ((digits += start2) > 6) {
                throw new IllegalArgumentException("year too long (up to 6 digits)");
            }
            if (digits >= 4) {
                this._bits |= 2;
                int n = this._CY = negyear ? -value : value;
                if (this._CY == 0) {
                    throw new IllegalArgumentException("year must not be zero");
                }
            } else if (digits > 0) {
                throw new IllegalArgumentException("year must be four digits (may pad with zeroes, e.g., 0560)");
            }
            if (ch != '-') {
                if (negyear && !this.hasYear()) {
                    throw new IllegalArgumentException();
                }
            } else {
                if (len - ++start2 >= 2 && (value = GDate.twoDigit(string, start2)) >= 1 && value <= 12) {
                    this._bits |= 4;
                    this._M = value;
                    start2 += 2;
                }
                char c = ch = start2 < len ? string.charAt(start2) : (char)'\u0000';
                if (ch != '-') {
                    if (!this.hasMonth()) {
                        throw new IllegalArgumentException();
                    }
                } else {
                    if (len - ++start2 >= 2 && (value = GDate.twoDigit(string, start2)) >= 1 && value <= 31) {
                        this._bits |= 8;
                        this._D = value;
                        start2 += 2;
                    }
                    if (!this.hasDay()) {
                        if (!this.hasMonth() || this.hasYear()) throw new IllegalArgumentException();
                        char c2 = ch = start2 < len ? string.charAt(start2) : (char)'\u0000';
                        if (ch != '-') throw new IllegalArgumentException();
                        ++start2;
                    }
                }
            }
        }
        if (start2 < len) {
            if (this.hasYear() || this.hasMonth() || this.hasDay()) {
                if (string.charAt(start2) != 'T') {
                    throw new IllegalArgumentException("date and time must be separated by 'T'");
                }
                ++start2;
            }
            if (len < start2 + 8 || string.charAt(start2 + 2) != ':' || string.charAt(start2 + 5) != ':') {
                throw new IllegalArgumentException();
            }
            int h = GDate.twoDigit(string, start2);
            if (h >= 24) {
                throw new IllegalArgumentException("hour must be between 00 and 23");
            }
            int m = GDate.twoDigit(string, start2 + 3);
            if (m >= 60) {
                throw new IllegalArgumentException("minute must be between 00 and 59");
            }
            int s = GDate.twoDigit(string, start2 + 6);
            if (s >= 60) {
                throw new IllegalArgumentException("second must be between 00 and 59");
            }
            BigDecimal fs = _zero;
            if ((start2 += 8) < len) {
                if (string.charAt(start2) != '.') {
                    throw new IllegalArgumentException();
                }
                if (start2 + 1 < len) {
                    for (int i = start2 + 1; i < len; ++i) {
                        if (GDate.isDigit(string.charAt(i))) continue;
                        throw new IllegalArgumentException();
                    }
                    try {
                        fs = new BigDecimal(((Object)string.subSequence(start2, len)).toString());
                    }
                    catch (Throwable e) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            this._bits |= 0x10;
            this._h = h;
            this._m = m;
            this._s = s;
            this._fs = fs;
        }
        if (this.isValid()) return;
        throw new IllegalArgumentException("invalid date");
    }

    public GDate(int year, int month, int day, int hour, int minute, int second, BigDecimal fraction) {
        this._bits = 30;
        this._CY = year;
        this._M = month;
        this._D = day;
        this._h = hour;
        this._m = minute;
        this._s = second;
        BigDecimal bigDecimal = this._fs = fraction == null ? _zero : fraction;
        if (!this.isValid()) {
            throw new IllegalArgumentException();
        }
    }

    public GDate(int year, int month, int day, int hour, int minute, int second, BigDecimal fraction, int tzSign, int tzHour, int tzMinute) {
        this._bits = 31;
        this._CY = year;
        this._M = month;
        this._D = day;
        this._h = hour;
        this._m = minute;
        this._s = second;
        this._fs = fraction == null ? _zero : fraction;
        this._tzsign = tzSign;
        this._tzh = tzHour;
        this._tzm = tzMinute;
        if (!this.isValid()) {
            throw new IllegalArgumentException();
        }
    }

    public GDate(Date date) {
        this(new GDateBuilder(date));
    }

    public GDate(Calendar calendar) {
        boolean isSetYear = calendar.isSet(1);
        boolean isSetEra = calendar.isSet(0);
        boolean isSetMonth = calendar.isSet(2);
        boolean isSetDay = calendar.isSet(5);
        boolean isSetHourOfDay = calendar.isSet(11);
        boolean isSetHour = calendar.isSet(10);
        boolean isSetAmPm = calendar.isSet(9);
        boolean isSetMinute = calendar.isSet(12);
        boolean isSetSecond = calendar.isSet(13);
        boolean isSetMillis = calendar.isSet(14);
        boolean isSetZone = calendar.isSet(15);
        boolean isSetDst = calendar.isSet(16);
        if (isSetYear) {
            int y = calendar.get(1);
            if (isSetEra && calendar instanceof GregorianCalendar && calendar.get(0) == 0) {
                y = -y;
            }
            this._bits |= 2;
            this._CY = y;
        }
        if (isSetMonth) {
            this._bits |= 4;
            this._M = calendar.get(2) + 1;
        }
        if (isSetDay) {
            this._bits |= 8;
            this._D = calendar.get(5);
        }
        boolean gotTime = false;
        int h = 0;
        int m = 0;
        int s = 0;
        BigDecimal fs = _zero;
        if (isSetHourOfDay) {
            h = calendar.get(11);
            gotTime = true;
        } else if (isSetHour && isSetAmPm) {
            h = calendar.get(10) + calendar.get(9) * 12;
            gotTime = true;
        }
        if (isSetMinute) {
            m = calendar.get(12);
            gotTime = true;
        }
        if (isSetSecond) {
            s = calendar.get(13);
            gotTime = true;
        }
        if (isSetMillis) {
            fs = BigDecimal.valueOf(calendar.get(14), 3);
            gotTime = true;
        }
        if (gotTime) {
            this._bits |= 0x10;
            this._h = h;
            this._m = m;
            this._s = s;
            this._fs = fs;
        }
        if (isSetZone) {
            int zoneOffsetInMilliseconds = calendar.get(15);
            if (isSetDst) {
                zoneOffsetInMilliseconds += calendar.get(16);
            }
            this._bits |= 1;
            if (zoneOffsetInMilliseconds == 0) {
                this._tzsign = 0;
                this._tzh = 0;
                this._tzm = 0;
                TimeZone zone = calendar.getTimeZone();
                String id = zone.getID();
                if (id != null && id.length() > 3) {
                    switch (id.charAt(3)) {
                        case '+': {
                            this._tzsign = 1;
                            break;
                        }
                        case '-': {
                            this._tzsign = -1;
                        }
                    }
                }
            } else {
                this._tzsign = zoneOffsetInMilliseconds < 0 ? -1 : 1;
                this._tzh = (zoneOffsetInMilliseconds *= this._tzsign) / 3600000;
                this._tzm = (zoneOffsetInMilliseconds - this._tzh * 3600000) / 60000;
            }
        }
    }

    public GDate(GDateSpecification gdate) {
        if (gdate.hasTimeZone()) {
            this._bits |= 1;
            this._tzsign = gdate.getTimeZoneSign();
            this._tzh = gdate.getTimeZoneHour();
            this._tzm = gdate.getTimeZoneMinute();
        }
        if (gdate.hasTime()) {
            this._bits |= 0x10;
            this._h = gdate.getHour();
            this._m = gdate.getMinute();
            this._s = gdate.getSecond();
            this._fs = gdate.getFraction();
        }
        if (gdate.hasDay()) {
            this._bits |= 8;
            this._D = gdate.getDay();
        }
        if (gdate.hasMonth()) {
            this._bits |= 4;
            this._M = gdate.getMonth();
        }
        if (gdate.hasYear()) {
            this._bits |= 2;
            this._CY = gdate.getYear();
        }
    }

    static final boolean isDigit(char ch) {
        return (char)(ch - 48) <= '\t';
    }

    static final boolean isSpace(char ch) {
        switch (ch) {
            case '\t': 
            case '\n': 
            case '\r': 
            case ' ': {
                return true;
            }
        }
        return false;
    }

    static final int digitVal(char ch) {
        return ch - 48;
    }

    private static final int twoDigit(CharSequence str, int index) {
        char ch1 = str.charAt(index);
        char ch2 = str.charAt(index + 1);
        if (!GDate.isDigit(ch1) || !GDate.isDigit(ch2)) {
            return 100;
        }
        return GDate.digitVal(ch1) * 10 + GDate.digitVal(ch2);
    }

    public final boolean isImmutable() {
        return true;
    }

    public int getFlags() {
        return this._bits;
    }

    public final boolean hasTimeZone() {
        return (this._bits & 1) != 0;
    }

    public final boolean hasYear() {
        return (this._bits & 2) != 0;
    }

    public final boolean hasMonth() {
        return (this._bits & 4) != 0;
    }

    public final boolean hasDay() {
        return (this._bits & 8) != 0;
    }

    public final boolean hasTime() {
        return (this._bits & 0x10) != 0;
    }

    public final boolean hasDate() {
        return (this._bits & 0xE) == 14;
    }

    public final int getYear() {
        return this._CY;
    }

    public final int getMonth() {
        return this._M;
    }

    public final int getDay() {
        return this._D;
    }

    public final int getHour() {
        return this._h;
    }

    public final int getMinute() {
        return this._m;
    }

    public final int getSecond() {
        return this._s;
    }

    public final BigDecimal getFraction() {
        return this._fs;
    }

    public final int getTimeZoneSign() {
        return this._tzsign;
    }

    public final int getTimeZoneHour() {
        return this._tzh;
    }

    public final int getTimeZoneMinute() {
        return this._tzm;
    }

    public int getMillisecond() {
        if (this._fs == null) {
            return 0;
        }
        return this._fs.setScale(3, 4).unscaledValue().intValue();
    }

    public String canonicalString() {
        this.ensureCanonicalString();
        return this._canonicalString;
    }

    public boolean isValid() {
        return GDateBuilder.isValidGDate(this);
    }

    public int getJulianDate() {
        return GDateBuilder.julianDateForGDate(this);
    }

    public XmlCalendar getCalendar() {
        return new XmlCalendar(this);
    }

    public Date getDate() {
        return GDateBuilder.dateForGDate(this);
    }

    public int compareToGDate(GDateSpecification datespec) {
        return GDateBuilder.compareGDate(this, datespec);
    }

    public int getBuiltinTypeCode() {
        return GDateBuilder.btcForFlags(this._bits);
    }

    public GDate add(GDurationSpecification duration) {
        GDateBuilder builder = new GDateBuilder(this);
        builder.addGDuration(duration);
        return builder.toGDate();
    }

    public GDate subtract(GDurationSpecification duration) {
        GDateBuilder builder = new GDateBuilder(this);
        builder.subtractGDuration(duration);
        return builder.toGDate();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GDate)) {
            return false;
        }
        this.ensureCanonicalString();
        return this._canonicalString.equals(((GDate)obj).canonicalString());
    }

    public int hashCode() {
        this.ensureCanonicalString();
        return this._canonicalString.hashCode();
    }

    private void ensureCanonicalString() {
        boolean needNormalize;
        if (this._canonicalString != null) {
            return;
        }
        boolean bl = needNormalize = this.hasTimeZone() && this.getTimeZoneSign() != 0 && this.hasTime() && this.hasDay() == this.hasMonth() && this.hasDay() == this.hasYear();
        if (!needNormalize && this.getFraction() != null && this.getFraction().scale() > 0) {
            BigInteger bi = this.getFraction().unscaledValue();
            boolean bl2 = needNormalize = bi.mod(GDateBuilder.TEN).signum() == 0;
        }
        if (!needNormalize) {
            this._canonicalString = this.toString();
        } else {
            GDateBuilder gdb = new GDateBuilder(this);
            gdb.normalize();
            this._canonicalString = gdb.toString();
        }
    }

    public String toString() {
        if (this._string == null) {
            this._string = GDate.formatGDate(this);
        }
        return this._string;
    }

    private static final int _padTwoAppend(char[] b, int i, int n) {
        if (!($assertionsDisabled || n >= 0 && n < 100)) {
            throw new AssertionError();
        }
        b[i] = _tensDigit[n];
        b[i + 1] = _onesDigit[n];
        return i + 2;
    }

    private static final int _padFourAppend(char[] b, int i, int n) {
        if (n < 0) {
            b[i++] = 45;
            n = -n;
        }
        if (n >= 10000) {
            String s = Integer.toString(n);
            s.getChars(0, s.length(), b, i);
            return i + s.length();
        }
        int q = n / 100;
        int r = n - q * 100;
        b[i] = _tensDigit[q];
        b[i + 1] = _onesDigit[q];
        b[i + 2] = _tensDigit[r];
        b[i + 3] = _onesDigit[r];
        return i + 4;
    }

    static final TimeZone timeZoneForGDate(GDateSpecification date) {
        if (!date.hasTimeZone()) {
            return TimeZone.getDefault();
        }
        if (date.getTimeZoneSign() == 0) {
            return GMTZONE;
        }
        if (date.getTimeZoneMinute() == 0 && date.getTimeZoneHour() <= 14 && date.getTimeZoneHour() >= 0) {
            return date.getTimeZoneSign() < 0 ? MINUSZONE[date.getTimeZoneHour()] : PLUSZONE[date.getTimeZoneHour()];
        }
        char[] zb = new char[9];
        zb[0] = 71;
        zb[1] = 77;
        zb[2] = 84;
        zb[3] = date.getTimeZoneSign() < 0 ? 45 : 43;
        GDate._padTwoAppend(zb, 4, date.getTimeZoneHour());
        zb[6] = 58;
        GDate._padTwoAppend(zb, 7, date.getTimeZoneMinute());
        return TimeZone.getTimeZone(new String(zb));
    }

    static String formatGDate(GDateSpecification spec) {
        BigDecimal fs = spec.getFraction();
        char[] message = new char[33 + (fs == null ? 0 : fs.scale())];
        int i = 0;
        if (spec.hasYear() || spec.hasMonth() || spec.hasDay()) {
            if (spec.hasYear()) {
                i = GDate._padFourAppend(message, 0, spec.getYear());
            } else {
                message[i++] = 45;
            }
            if (spec.hasMonth() || spec.hasDay()) {
                message[i++] = 45;
                if (spec.hasMonth()) {
                    i = GDate._padTwoAppend(message, i, spec.getMonth());
                }
                if (spec.hasDay()) {
                    message[i++] = 45;
                    i = GDate._padTwoAppend(message, i, spec.getDay());
                }
            }
            if (spec.hasTime()) {
                message[i++] = 84;
            }
        }
        if (spec.hasTime()) {
            String frac;
            int point;
            i = GDate._padTwoAppend(message, i, spec.getHour());
            message[i++] = 58;
            i = GDate._padTwoAppend(message, i, spec.getMinute());
            message[i++] = 58;
            i = GDate._padTwoAppend(message, i, spec.getSecond());
            if (fs != _zero && (point = (frac = fs.toString()).indexOf(46)) >= 0) {
                frac.getChars(point, frac.length(), message, i);
                i += frac.length() - point;
            }
        }
        if (spec.hasTimeZone()) {
            if (spec.getTimeZoneSign() == 0) {
                message[i++] = 90;
            } else {
                message[i++] = spec.getTimeZoneSign() > 0 ? 43 : 45;
                i = GDate._padTwoAppend(message, i, spec.getTimeZoneHour());
                message[i++] = 58;
                i = GDate._padTwoAppend(message, i, spec.getTimeZoneMinute());
            }
        }
        return new String(message, 0, i);
    }

    static {
        $assertionsDisabled = !GDate.class.desiredAssertionStatus();
        _zero = BigDecimal.valueOf(0L);
        _one = BigDecimal.valueOf(1L);
        _tensDigit = new char[]{'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
        _onesDigit = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        GMTZONE = TimeZone.getTimeZone("GMT");
        MINUSZONE = new TimeZone[]{TimeZone.getTimeZone("GMT-00:00"), TimeZone.getTimeZone("GMT-01:00"), TimeZone.getTimeZone("GMT-02:00"), TimeZone.getTimeZone("GMT-03:00"), TimeZone.getTimeZone("GMT-04:00"), TimeZone.getTimeZone("GMT-05:00"), TimeZone.getTimeZone("GMT-06:00"), TimeZone.getTimeZone("GMT-07:00"), TimeZone.getTimeZone("GMT-08:00"), TimeZone.getTimeZone("GMT-09:00"), TimeZone.getTimeZone("GMT-10:00"), TimeZone.getTimeZone("GMT-11:00"), TimeZone.getTimeZone("GMT-12:00"), TimeZone.getTimeZone("GMT-13:00"), TimeZone.getTimeZone("GMT-14:00")};
        PLUSZONE = new TimeZone[]{TimeZone.getTimeZone("GMT+00:00"), TimeZone.getTimeZone("GMT+01:00"), TimeZone.getTimeZone("GMT+02:00"), TimeZone.getTimeZone("GMT+03:00"), TimeZone.getTimeZone("GMT+04:00"), TimeZone.getTimeZone("GMT+05:00"), TimeZone.getTimeZone("GMT+06:00"), TimeZone.getTimeZone("GMT+07:00"), TimeZone.getTimeZone("GMT+08:00"), TimeZone.getTimeZone("GMT+09:00"), TimeZone.getTimeZone("GMT+10:00"), TimeZone.getTimeZone("GMT+11:00"), TimeZone.getTimeZone("GMT+12:00"), TimeZone.getTimeZone("GMT+13:00"), TimeZone.getTimeZone("GMT+14:00")};
    }
}

