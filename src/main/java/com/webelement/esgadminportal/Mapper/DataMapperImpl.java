package com.webelement.esgadminportal.Mapper;

import java.time.temporal.ChronoUnit;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.webelement.esgadminportal.common.DataInfoDTO;
import com.webelement.esgadminportal.entity.DataEntity;

@Component
public class DataMapperImpl implements DataMapper {

	@Override
	public DataInfoDTO toInfoDto(DataEntity d) {
		if (d == null) {
			return null;
		}

		Long noOfDays = null;
		if (d.getOccurrence() != null && d.getDetection() != null) {
			noOfDays = ChronoUnit.DAYS.between(d.getOccurrence(), d.getDetection()) + 1;
		}

		return DataInfoDTO.builder()
				.dataId(d.getId())
				.entityCode(d.getCode())
				.state(d.getState())
				.branchCategory(d.getCatOfBranch())
				.perpetratorStatus(d.getStatusOfPerpetrator())
				.accountType(d.getTypeOfAccount())
				.accountTypeOther(d.getTypeOfAccOther())
				.industrySector(d.getSecOfAcc())
				.borrowalAccount(d.getBorrowalAcc())
				.bankingArrangement(d.getBankingArrangement())
				.areaOfOperation(d.getAreaOfOperation())
				.areaOther(d.getAreaOther())
				.fraudClassification(d.getClassificationOfFraud())
				.classificationOther(d.getClassificationOther())
				.fraudType(d.getTypeOfFraud())
				.fraudTypeOther(d.getFraudTypeOther())
				.totalAmount(d.getTotalAmount())
				.dateOfOccurrence(d.getOccurrence())
				.dateOfDetection(d.getDetection())
				.dateOfClassification(d.getClassification())
				.dateReportedToRbi(d.getReportedToRbi())
				.delayReason(d.getDelayReason())
				.dateOfFullPayment(d.getFullPaymentSettlement())
				.howDetected(d.getDetectionMethod())
				.detectionOtherSource(d.getDetectionOtherSource())
				.committedBy(d.getFraudCommittedBy())
				.controlOfficeDetected(d.getControllingOfficeDetect())
				.internalAuditConducted(d.getInternalAuditConducted())
				.whyNotDetected(d.getAuditDetectionReason())
				.actionTaken(d.getAuditActionTaken())
				.leaComplaint(d.getLeaComplaint())
				.stepsTaken(d.getPreventiveSteps())
				.amountRecovered(d.getAmountRecovered())
				.lossToBank(d.getLossToBank())
				.provisionHeld(d.getProvisionHeld())
				.amountWrittenOff(d.getAmountWrittenOff())
				.compromiseDone(d.getCompromiseSettlement())
				.compromiseAmount(d.getCompromiseAmount())
				.status(d.getStatus())
				.addedBy(d.getAddedBy())
				.bankName(d.getBank() != null ? d.getBank().getName() : null)
				.noOfDays(noOfDays)
				.build();
	}

	@Override
	public Page<DataInfoDTO> toInfoDtoPage(Page<DataEntity> page) {
		return page.map(this::toInfoDto);
	}
}