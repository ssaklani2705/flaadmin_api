package com.webelement.esgadminportal.common;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ModulePermissionDTO {

	@JsonIgnore
	private Integer userId;
	private Integer moduleId;
	private String name;
	private Integer type;
	private String addPer;
	private String editPer;
	private String deletePer;
	private String approvePer;
	private String adminApprovePer;
	private String viewPer;
	private String exportExcel;

}
