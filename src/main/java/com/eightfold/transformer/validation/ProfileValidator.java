package com.eightfold.transformer.validation;

import com.eightfold.transformer.model.CandidateProfile;

public class ProfileValidator {

    public boolean validate(CandidateProfile profile) {

        if (profile.getFullName() == null)
            return false;

        if (profile.getEmails() == null)
            return false;

        return true;
    }
}