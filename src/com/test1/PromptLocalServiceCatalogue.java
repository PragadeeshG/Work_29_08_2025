package com.test1;

public class PromptLocalServiceCatalogue {
	private Integer digNoteId;
	private String digNoteXml;
	private String requestVisualization;
	private boolean mockResponse;
	private String setApiConnected;
	private String activeId;
	private String dispatchMessage;
	private Integer activeConversationId;
	private String randomUUID;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public PromptLocalServiceCatalogue() {

	}

	public PromptLocalServiceCatalogue(Integer digNoteId, String digNoteXml, String requestVisualization,
			boolean mockResponse, String setApiConnected, String activeId, String dispatchMessage,
			Integer activeConversationId, String randomUUID, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.digNoteId = digNoteId;
		this.digNoteXml = digNoteXml;
		this.requestVisualization = requestVisualization;
		this.mockResponse = mockResponse;
		this.setApiConnected = setApiConnected;
		this.activeId = activeId;
		this.dispatchMessage = dispatchMessage;
		this.activeConversationId = activeConversationId;
		this.randomUUID = randomUUID;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public Integer getDigNoteId() {
		return digNoteId;
	}

	public void setDigNoteId(Integer digNoteId) {
		this.digNoteId = digNoteId;
	}

	public String getDigNoteXml() {
		return digNoteXml;
	}

	public void setDigNoteXml(String digNoteXml) {
		this.digNoteXml = digNoteXml;
	}

	public String getRequestVisualization() {
		return requestVisualization;
	}

	public void setRequestVisualization(String requestVisualization) {
		this.requestVisualization = requestVisualization;
	}

	public boolean isMockResponse() {
		return mockResponse;
	}

	public void setMockResponse(boolean mockResponse) {
		this.mockResponse = mockResponse;
	}

	public String getSetApiConnected() {
		return setApiConnected;
	}

	public void setSetApiConnected(String setApiConnected) {
		this.setApiConnected = setApiConnected;
	}

	public String getActiveId() {
		return activeId;
	}

	public void setActiveId(String activeId) {
		this.activeId = activeId;
	}

	public String getDispatchMessage() {
		return dispatchMessage;
	}

	public void setDispatchMessage(String dispatchMessage) {
		this.dispatchMessage = dispatchMessage;
	}

	public Integer getActiveConversationId() {
		return activeConversationId;
	}

	public void setActiveConversationId(Integer activeConversationId) {
		this.activeConversationId = activeConversationId;
	}

	public String getRandomUUID() {
		return randomUUID;
	}

	public void setRandomUUID(String randomUUID) {
		this.randomUUID = randomUUID;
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
