create table if not exists codespace_service_catalogue(
code_space_id Integer not null,
code_space_name varchar(255) null,
extension varchar(255) null,
reload_applicable char null,
relaod_extractor varchar(255) null,
code_space_count Integer null,
compare_time_stamp char null,
binary_count Integer null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint codespace_service_catalogue_pk primary key(code_space_id));