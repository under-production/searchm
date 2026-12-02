/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.extensions.java6.auth.oauth2;

import com.google.api.client.extensions.java6.auth.oauth2.VerificationCodeReceiver;
import java.util.Scanner;

public abstract class AbstractPromptReceiver
implements VerificationCodeReceiver {
    public String waitForCode() {
        String code;
        do {
            System.out.print("Please enter code: ");
        } while ((code = new Scanner(System.in).nextLine()).isEmpty());
        return code;
    }

    public void stop() {
    }
}

