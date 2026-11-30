package com.webelement.esgadminportal.common;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DataInfoDTO {

	private Integer dataId;
	private String entityCode;
	private String state;
	private String branchCategory;
	private String perpetratorStatus;
	private String accountType;
	private String accountTypeOther;
	private String industrySector;
	private String borrowalAccount; // added
	private String bankingArrangement; // added
	private String areaOfOperation;
	private String areaOther;
	private String fraudClassification; // added
	private String classificationOther; // added
	private String fraudType;
	private String fraudTypeOther;

	@JsonSerialize(using = IndianAmountSerializer.class)
	private BigDecimal totalAmount;

	private LocalDate dateOfOccurrence;
	private LocalDate dateOfDetection;
	private LocalDate dateOfClassification;
	private LocalDate dateReportedToRbi;
	private String delayReason; // added
	private LocalDate dateOfFullPayment; // added
	private String howDetected;
	private String detectionOtherSource;
	private String committedBy; // added
	private String controlOfficeDetected; // added
	private String internalAuditConducted; // added
	private String whyNotDetected; // added
	private String actionTaken; // added
	private String leaComplaint; // added
	private String stepsTaken; // added

	@JsonSerialize(using = IndianAmountSerializer.class)
	private BigDecimal amountRecovered; // added

	@JsonSerialize(using = IndianAmountSerializer.class)
	private BigDecimal lossToBank; // added

	@JsonSerialize(using = IndianAmountSerializer.class)
	private BigDecimal provisionHeld; // added

	@JsonSerialize(using = IndianAmountSerializer.class)
	private BigDecimal amountWrittenOff; // added

	private String compromiseDone; // added

	@JsonSerialize(using = IndianAmountSerializer.class)
	private BigDecimal compromiseAmount; // added

	private Integer status;
	private Integer addedBy;
	private String bankName;
	private Long noOfDays;

	public DataInfoDTO(Integer dataId, String entityCode, String state, String branchCategory, String perpetratorStatus,
			String accountType, String industrySector, String areaOfOperation, String fraudType, BigDecimal totalAmount,
			LocalDate dateOfOccurrence, LocalDate dateOfDetection, LocalDate dateOfClassification,
			LocalDate dateReportedToRbi, String howDetected, Integer status, Integer addedBy, String accountTypeOther,
			String areaOther, String fraudTypeOther, String detectionOtherSource) {
		this.dataId = dataId;
		this.entityCode = entityCode;
		this.state = state;
		this.branchCategory = branchCategory;
		this.perpetratorStatus = perpetratorStatus;
		this.accountType = accountType;
		this.industrySector = industrySector;
		this.areaOfOperation = areaOfOperation;
		this.fraudType = fraudType;
		this.totalAmount = totalAmount;
		this.dateOfOccurrence = dateOfOccurrence;
		this.dateOfDetection = dateOfDetection;
		this.dateOfClassification = dateOfClassification;
		this.dateReportedToRbi = dateReportedToRbi;
		this.howDetected = howDetected;
		this.status = status;
		this.addedBy = addedBy;
		this.accountTypeOther = accountTypeOther;
		this.areaOther = areaOther;
		this.fraudTypeOther = fraudTypeOther;
		this.detectionOtherSource = detectionOtherSource;
	}

}