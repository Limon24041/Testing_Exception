public class DeptValidator {

    public static void validateDept(String dept) throws InvalidDeptException {

        String[] valid = {"CSE", "ICT", "EEE", "BBA", "ME", "CE"};

        boolean ok = false;
        for (String d : valid) {
            if (d.equalsIgnoreCase(dept)) {
                ok = true;
                break;
            }
        }

        if (!ok) {
            throw new InvalidDeptException("Invalid Department! Allowed: CSE, ICT, EEE, BBA, ME, CE");
        }
    }
}
