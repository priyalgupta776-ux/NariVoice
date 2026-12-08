package NariVoice.NariVoice;

public class ScreeningEvaluator {

    public ScreeningResult evaluate(ScreeningState state) {

        ScreeningResult result = new ScreeningResult();

        boolean relevantSymptom = false;

        // 1. Period-related pain affecting daily activities
        if (state.periodRelatedPain.equals("yes")
        && state.affectsDailyLife.equals("yes")) { 

            relevantSymptom = true;

            result.reasons.add(
        "Period-related pain is affecting daily activities"
);
            
        }

        // 2. Chronic pain
        if (state.periodRelatedPain.equals("yes")
        && state.painDurationMonths >= 6)  {

    relevantSymptom = true;

    result.reasons.add(
            "Pelvic or period-related pain has been reported for 6 months or longer"
    );
}

        // 3. Pain during bowel movements
        if (state.painDuringBowelMovement.equals("yes")) {

            relevantSymptom = true;

            result.reasons.add(
                    "Pain during bowel movements has been reported"
            );
        }

        // 4. Pain during urination
        if (state.painDuringUrination.equals("yes")) {

            relevantSymptom = true;

            result.reasons.add(
                    "Pain during urination has been reported"
            );
        }

        // 5. Infertility together with another relevant symptom
        if (state.infertility.equals("yes")
                && relevantSymptom) {

            result.reasons.add(
                    "Infertility has been reported along with other relevant symptoms"
            );
        }

        // 6. Final screening outcome
        if (relevantSymptom) {

            result.status =
        "Clinical evaluation should be considered";

result.message =
        "The reported symptoms include features that warrant clinical evaluation. This is not a diagnosis.";

result.nextStep =
        "Consult a qualified healthcare professional.";

        } else {

            result.status =
        "No specific screening flag identified";

result.message =
        "No specific screening flag was identified from the information provided. This does not rule out a medical condition.";

result.nextStep =
        "Consult a healthcare professional if symptoms continue or worsen.";
        }

        return result;
    }
}