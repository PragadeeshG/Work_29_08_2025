create table if not exists prompt_local_service_catalogue(
dig_note_id Integer not null,
dig_note_xml varchar(255) null,
request_visualization varchar(255) null,
mock_response char null,
set_api_connected varchar(255) null,
active_id varchar(255) null,
dispatch_message varchar(255) null,
active_conversation_id Integer null,
random_uuid varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint prompt_local_service_catalogue_pk primary key(dig_note_id));