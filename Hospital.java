
    class Doctor {
    void consultationFee() {
        System.out.println("General consultation fee: Rs.500");
    }
}

class Dentist extends Doctor {
    void consultationFee() {
        System.out.println("Dentist consultation fee: Rs.800");
    }
}

class Cardiologist extends Doctor {
    void consultationFee() {
        System.out.println("Cardiologist consultation fee: Rs.1200");
    }
}

class Surgeon extends Doctor {
    void consultationFee() {
        System.out.println("Surgeon consultation fee: Rs.1500");
    }
}

public class Hospital {
    public static void main(String[] args) {
        Doctor d = new Doctor();
        Dentist den = new Dentist();
        Cardiologist c = new Cardiologist();
        Surgeon s = new Surgeon();

        d.consultationFee();
        den.consultationFee();
        c.consultationFee();
        s.consultationFee();
    }
}



