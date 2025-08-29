package com.test1;

public class CodespaceServiceCatalogue {
	private Integer codeSpaceId;
	private String codeSpaceName;
	private String extension;
	private boolean reloadApplicable;
	private String reloadExtractor;
	private Integer codeSpaceCount;
	private boolean compareTimestamp;
	private Integer binaryCount;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public CodespaceServiceCatalogue() {

	}

	public CodespaceServiceCatalogue(Integer codeSpaceId, String codeSpaceName, String extension,
			boolean reloadApplicable, String reloadExtractor, Integer codeSpaceCount, boolean compareTimestamp,
			Integer binaryCount, String creationDate, String modifiedDate, String entityState) {
		super();
		this.codeSpaceId = codeSpaceId;
		this.codeSpaceName = codeSpaceName;
		this.extension = extension;
		this.reloadApplicable = reloadApplicable;
		this.reloadExtractor = reloadExtractor;
		this.codeSpaceCount = codeSpaceCount;
		this.compareTimestamp = compareTimestamp;
		this.binaryCount = binaryCount;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public Integer getCodeSpaceId() {
		return codeSpaceId;
	}

	public void setCodeSpaceId(Integer codeSpaceId) {
		this.codeSpaceId = codeSpaceId;
	}

	public String getCodeSpaceName() {
		return codeSpaceName;
	}

	public void setCodeSpaceName(String codeSpaceName) {
		this.codeSpaceName = codeSpaceName;
	}

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public boolean isReloadApplicable() {
		return reloadApplicable;
	}

	public void setReloadApplicable(boolean reloadApplicable) {
		this.reloadApplicable = reloadApplicable;
	}

	public String getReloadExtractor() {
		return reloadExtractor;
	}

	public void setReloadExtractor(String reloadExtractor) {
		this.reloadExtractor = reloadExtractor;
	}

	public Integer getCodeSpaceCount() {
		return codeSpaceCount;
	}

	public void setCodeSpaceCount(Integer codeSpaceCount) {
		this.codeSpaceCount = codeSpaceCount;
	}

	public boolean isCompareTimestamp() {
		return compareTimestamp;
	}

	public void setCompareTimestamp(boolean compareTimestamp) {
		this.compareTimestamp = compareTimestamp;
	}

	public Integer getBinaryCount() {
		return binaryCount;
	}

	public void setBinaryCount(Integer binaryCount) {
		this.binaryCount = binaryCount;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
