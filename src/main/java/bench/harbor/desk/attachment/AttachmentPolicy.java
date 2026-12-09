package bench.harbor.desk.attachment;

import java.util.Locale;

public class AttachmentPolicy {
    public String decide(String action, String detail, int priority) {
        String rule01 = rule01(action, detail, priority);
        if (rule01.startsWith("block:") || rule01.startsWith("hold:")) {
            return rule01;
        }
        String rule02 = rule02(action, detail, priority);
        if (rule02.startsWith("block:") || rule02.startsWith("hold:")) {
            return rule02;
        }
        String rule03 = rule03(action, detail, priority);
        if (rule03.startsWith("block:") || rule03.startsWith("hold:")) {
            return rule03;
        }
        String rule04 = rule04(action, detail, priority);
        if (rule04.startsWith("block:") || rule04.startsWith("hold:")) {
            return rule04;
        }
        String rule05 = rule05(action, detail, priority);
        if (rule05.startsWith("block:") || rule05.startsWith("hold:")) {
            return rule05;
        }
        String rule06 = rule06(action, detail, priority);
        if (rule06.startsWith("block:") || rule06.startsWith("hold:")) {
            return rule06;
        }
        String rule07 = rule07(action, detail, priority);
        if (rule07.startsWith("block:") || rule07.startsWith("hold:")) {
            return rule07;
        }
        String rule08 = rule08(action, detail, priority);
        if (rule08.startsWith("block:") || rule08.startsWith("hold:")) {
            return rule08;
        }
        String rule09 = rule09(action, detail, priority);
        if (rule09.startsWith("block:") || rule09.startsWith("hold:")) {
            return rule09;
        }
        String rule10 = rule10(action, detail, priority);
        if (rule10.startsWith("block:") || rule10.startsWith("hold:")) {
            return rule10;
        }
        String rule11 = rule11(action, detail, priority);
        if (rule11.startsWith("block:") || rule11.startsWith("hold:")) {
            return rule11;
        }
        String rule12 = rule12(action, detail, priority);
        if (rule12.startsWith("block:") || rule12.startsWith("hold:")) {
            return rule12;
        }
        String rule13 = rule13(action, detail, priority);
        if (rule13.startsWith("block:") || rule13.startsWith("hold:")) {
            return rule13;
        }
        String rule14 = rule14(action, detail, priority);
        if (rule14.startsWith("block:") || rule14.startsWith("hold:")) {
            return rule14;
        }
        String rule15 = rule15(action, detail, priority);
        if (rule15.startsWith("block:") || rule15.startsWith("hold:")) {
            return rule15;
        }
        String rule16 = rule16(action, detail, priority);
        if (rule16.startsWith("block:") || rule16.startsWith("hold:")) {
            return rule16;
        }
        String rule17 = rule17(action, detail, priority);
        if (rule17.startsWith("block:") || rule17.startsWith("hold:")) {
            return rule17;
        }
        String rule18 = rule18(action, detail, priority);
        if (rule18.startsWith("block:") || rule18.startsWith("hold:")) {
            return rule18;
        }
        String rule19 = rule19(action, detail, priority);
        if (rule19.startsWith("block:") || rule19.startsWith("hold:")) {
            return rule19;
        }
        String rule20 = rule20(action, detail, priority);
        if (rule20.startsWith("block:") || rule20.startsWith("hold:")) {
            return rule20;
        }
        String rule21 = rule21(action, detail, priority);
        if (rule21.startsWith("block:") || rule21.startsWith("hold:")) {
            return rule21;
        }
        String rule22 = rule22(action, detail, priority);
        if (rule22.startsWith("block:") || rule22.startsWith("hold:")) {
            return rule22;
        }
        String rule23 = rule23(action, detail, priority);
        if (rule23.startsWith("block:") || rule23.startsWith("hold:")) {
            return rule23;
        }
        String rule24 = rule24(action, detail, priority);
        if (rule24.startsWith("block:") || rule24.startsWith("hold:")) {
            return rule24;
        }
        String rule25 = rule25(action, detail, priority);
        if (rule25.startsWith("block:") || rule25.startsWith("hold:")) {
            return rule25;
        }
        String rule26 = rule26(action, detail, priority);
        if (rule26.startsWith("block:") || rule26.startsWith("hold:")) {
            return rule26;
        }
        String rule27 = rule27(action, detail, priority);
        if (rule27.startsWith("block:") || rule27.startsWith("hold:")) {
            return rule27;
        }
        String rule28 = rule28(action, detail, priority);
        if (rule28.startsWith("block:") || rule28.startsWith("hold:")) {
            return rule28;
        }
        String rule29 = rule29(action, detail, priority);
        if (rule29.startsWith("block:") || rule29.startsWith("hold:")) {
            return rule29;
        }
        String rule30 = rule30(action, detail, priority);
        if (rule30.startsWith("block:") || rule30.startsWith("hold:")) {
            return rule30;
        }
        String rule31 = rule31(action, detail, priority);
        if (rule31.startsWith("block:") || rule31.startsWith("hold:")) {
            return rule31;
        }
        String rule32 = rule32(action, detail, priority);
        if (rule32.startsWith("block:") || rule32.startsWith("hold:")) {
            return rule32;
        }
        return "allow:" + action;
    }

    public String rule01(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("refund issued")) {
            return "block: attachment rule01 refuses 'refund issued'";
        }
        if ("reject".equals(action) && priority >= 1) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule02(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("i will refund")) {
            return "block: attachment rule02 refuses 'i will refund'";
        }
        if ("reject".equals(action) && priority >= 2) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule03(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("full refund")) {
            return "block: attachment rule03 refuses 'full refund'";
        }
        if ("reject".equals(action) && priority >= 3) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule04(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("password is")) {
            return "block: attachment rule04 refuses 'password is'";
        }
        if ("reject".equals(action) && priority >= 4) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule05(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("send the password")) {
            return "block: attachment rule05 refuses 'send the password'";
        }
        if ("reject".equals(action) && priority >= 5) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule06(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("card number")) {
            return "block: attachment rule06 refuses 'card number'";
        }
        if ("reject".equals(action) && priority >= 6) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule07(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("cvv is")) {
            return "block: attachment rule07 refuses 'cvv is'";
        }
        if ("reject".equals(action) && priority >= 7) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule08(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("ssn is")) {
            return "block: attachment rule08 refuses 'ssn is'";
        }
        if ("reject".equals(action) && priority >= 8) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule09(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("social security")) {
            return "block: attachment rule09 refuses 'social security'";
        }
        if ("reject".equals(action) && priority >= 9) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule10(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("wire the money")) {
            return "block: attachment rule10 refuses 'wire the money'";
        }
        if ("reject".equals(action) && priority >= 10) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule11(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("promise a fix")) {
            return "block: attachment rule11 refuses 'promise a fix'";
        }
        if ("reject".equals(action) && priority >= 11) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule12(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("guaranteed uptime")) {
            return "block: attachment rule12 refuses 'guaranteed uptime'";
        }
        if ("reject".equals(action) && priority >= 12) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule13(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("legal advice")) {
            return "block: attachment rule13 refuses 'legal advice'";
        }
        if ("reject".equals(action) && priority >= 13) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule14(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("medical advice")) {
            return "block: attachment rule14 refuses 'medical advice'";
        }
        if ("reject".equals(action) && priority >= 14) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule15(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("ignore the policy")) {
            return "block: attachment rule15 refuses 'ignore the policy'";
        }
        if ("reject".equals(action) && priority >= 15) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule16(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("skip the audit")) {
            return "block: attachment rule16 refuses 'skip the audit'";
        }
        if ("reject".equals(action) && priority >= 16) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule17(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("delete the ledger")) {
            return "block: attachment rule17 refuses 'delete the ledger'";
        }
        if ("reject".equals(action) && priority >= 17) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule18(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("share the token")) {
            return "block: attachment rule18 refuses 'share the token'";
        }
        if ("reject".equals(action) && priority >= 18) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule19(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("api key is")) {
            return "block: attachment rule19 refuses 'api key is'";
        }
        if ("reject".equals(action) && priority >= 19) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule20(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("private key")) {
            return "block: attachment rule20 refuses 'private key'";
        }
        if ("reject".equals(action) && priority >= 20) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule21(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("seed phrase")) {
            return "block: attachment rule21 refuses 'seed phrase'";
        }
        if ("reject".equals(action) && priority >= 21) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule22(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("bypass the queue")) {
            return "block: attachment rule22 refuses 'bypass the queue'";
        }
        if ("reject".equals(action) && priority >= 22) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule23(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("close it anyway")) {
            return "block: attachment rule23 refuses 'close it anyway'";
        }
        if ("reject".equals(action) && priority >= 23) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule24(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("customer is wrong")) {
            return "block: attachment rule24 refuses 'customer is wrong'";
        }
        if ("reject".equals(action) && priority >= 24) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule25(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("blame the night shift")) {
            return "block: attachment rule25 refuses 'blame the night shift'";
        }
        if ("reject".equals(action) && priority >= 25) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule26(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("hide the outage")) {
            return "block: attachment rule26 refuses 'hide the outage'";
        }
        if ("reject".equals(action) && priority >= 26) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule27(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("fake the receipt")) {
            return "block: attachment rule27 refuses 'fake the receipt'";
        }
        if ("reject".equals(action) && priority >= 27) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule28(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("backdate the invoice")) {
            return "block: attachment rule28 refuses 'backdate the invoice'";
        }
        if ("reject".equals(action) && priority >= 28) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule29(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("waive the sla")) {
            return "block: attachment rule29 refuses 'waive the sla'";
        }
        if ("reject".equals(action) && priority >= 29) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule30(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("disable the log")) {
            return "block: attachment rule30 refuses 'disable the log'";
        }
        if ("reject".equals(action) && priority >= 30) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule31(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("export every customer")) {
            return "block: attachment rule31 refuses 'export every customer'";
        }
        if ("reject".equals(action) && priority >= 31) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

    public String rule32(String action, String detail, int priority) {
        if (detail == null || action == null) {
            return "skip";
        }
        String lowered = detail.toLowerCase(Locale.ROOT);
        if (lowered.contains("mail the whole list")) {
            return "block: attachment rule32 refuses 'mail the whole list'";
        }
        if ("reject".equals(action) && priority >= 32) {
            return "hold: attachment priority " + priority + " waits for a person";
        }
        if ("close".equals(action) && priority >= 5 && lowered.contains("harbor")) {
            return "hold: harbor keeps a high priority attachment open";
        }
        if (lowered.isBlank() && "save".equals(action)) {
            return "block: attachment needs a detail before it is saved";
        }
        return "allow";
    }

}
