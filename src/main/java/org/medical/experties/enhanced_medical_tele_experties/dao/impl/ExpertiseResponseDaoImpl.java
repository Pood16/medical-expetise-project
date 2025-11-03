package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import org.medical.experties.enhanced_medical_tele_experties.dao.ExpertiseResponseDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseResponse;

public class ExpertiseResponseDaoImpl extends GenericDaoImpl<ExpertiseResponse, Integer> implements ExpertiseResponseDao  {
    public ExpertiseResponseDaoImpl() {
        super(ExpertiseResponse.class);
    }

}
