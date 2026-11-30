public class JobEligibility {
    public static void main(String[] args) {
    int age = 18;
    boolean hasDegree  = false;
    boolean hasExperiene = true;

    boolean isEligible = age >= 18 && (hasDegree || hasExperiene);
    System.out.println(isEligible);
    }
}