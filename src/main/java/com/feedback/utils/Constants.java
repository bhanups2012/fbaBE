package com.feedback.utils;

public class Constants {

	// FORM CONST
	public static final String TMPLT_FORM_TITLE = "$$TITLE$$";
	public static final String TMPLT_FORM_HEAD = "$$FORM_HEADER$$";
	public static final String TMPLT_FORM_ID = "$$ID$$";
	public static final String TMPLT_FORM_FORM_ID = "$$FORM_ID$$";
	public static final String TMPLT_FORM_TBODY = "$$TBODY_CONTENTS$$";
	public static final String TMPLT_FORM_HEADERS = "$$OTHER_HEADERS$$";
	public static final String TMPLT_FORM_ACTION = "$$FORM_ACTION$$";
	public static final String TMPLT_CONTEXT_PATH = "$$CONTEXT_PATH$$";
	public static final String LISTHEADER = "$$LISTHEADER$$";
	public static final String DATEPICKERS = "$$DATEPICKERS$$";
	public static final String HEADER = "$$HEADER_LOAD$$";

	// DESIGN CONST
	public static final String HTML_REQUIRED_MARK = "<span style='color: red;'>*</>";
	public static final String REGEX_WHITESPACE = "\\s";

	public static final String CLIENT_FILE_PATH = "/WEB-INF/clientForms/";
	public static final String CLIENT_JSON_FILE_PATH = "/WEB-INF/clientForms/";

	public static final String HTML_FILE_PATH = "/WEB-INF/clientForms/";

	public static final String TMP_HTML_FILE_PATH = "/WEB-INF/html/tmp/";

	public static final String TEMPLATE_FILE_LIST_PATH = "templates/formListTemplate";
	public static final String TEMPLATE_FILE_PATH = "templates/template";
	public static final String TEMPLATE_EMAIL_FILE_PATH = "templates/gmailTemplete/userCreateOtpMail.html";
	public static final String TEMPLATE_EMAIL_SUCCESS_FILE_PATH = "templates/gmailTemplete/registrationSuccess.html";
	public static final String TEMPLATE_EMAIL_PASSWORD_PATH = "templates/gmailTemplete/passwordRecovery.html";
	public static final String USER_VERIFY_OTP_EMAIL = "templates/gmailTemplete/otpVerifyMail.html";

	/**
	 * for header load
	 */
	public static final String TEMPLATE_HEADER_NON_USER = "templates/header/headerNonUser";
	public static final String TEMPLATE_HEADER_USER = "templates/header/headerUser";

	/*
	 * public static final String BACKUP_PATH_HTML = "L:/dynaform/"; public static
	 * final String BACKUP_PATH_JSON = "L:/dynaform/";
	 */
	public static final String JSP_FILE_PATH_FOR_VIEW = "WEB-INF/jsp/formView.jsp";

	// DB CONST
	public static final String DB_TABLE_PK = "$$PK$$";
	public static final String DB_TABLE = "$$TABLE$$";
	public static final String DB_COLUMNS = "$$COLUMNS$$";
	public static final String DB_VALUES = "$$VALUES$$";
	public static final String DB_UPDATE_DATA = "$$UPDATEDATA$$";

	public static final String DB_INSERT_STATEMENT = "insert into user_all_form_data_m($$COLUMNS$$) values($$VALUES$$)";
	public static final String DB_UPDATE_STATEMENT = "update $$TABLE$$ set $$UPDATEDATA$$ where id = $$PK$$";
	public static final String DB_STATUS_0 = "status = 0";
	public static final String DB_DROP_TABLE = "DROP TABLE `$$tableName$$`";
	public static final String DB_DROP_TABLE_NAME = "$$tableName$$";

	public static final String FILE_EXT_HTML = ".html";
	public static final String FILE_EXT_JSON = ".json";
	public static final String EMPTY_JSON_NOTATION = "{}";

	public static final String LISTTEMPLATE = "formListTemplate";
	public static final String FORMLIST = "_list";
	public static final String JSP_EXT = ".jsp";
	public static final String STATUS_ZERO = "0";
	public static final String SUCCCESS = "success";

	// STRINF ZERO
	public static final String ZERO = "0";
	public static final String ONE = "1";
	public static final String FIVE = "5";

	// INT ZERO
	public static final int iZERO = 0;
	public static final int iONE = 1;
	public static final int iFIVE = 5;

	// SYMBOL
	public static final String UNDERSCORE = "_";

	public static final String JSP_PAGE_PATH_FOR_ACTION = "clientForms/";

	public static final String USER_ALL_FORM_DATA_M = "user_all_form_data_m";

	public static final String ADMIN = "ADMIN";

	public static final String FBA_OTP_VERIFICATION = "FBA OTP Varification";

	// response key
	public static final String ERROR = "error";
	public static final String FBA_PROFILE = "fbaProfile";
	public static final String SUCCESS = "success";

	// response message
	public static final String FIND_EMAIL_AND_USER_ERROR = "User is not register with us, Please Register for giving FBA";
	public static final String CHECK_REQ_USER_AND_RES_USER_ERROR = "User Already submitted response on : ";
	public static final String USER_SET_DEACTIVATE_PROFILE = "FBA Requested user has deactivated the profile";
	public static final String RES_AND_REQ_USER_ID_SAME  = "This FBA belong to your account.You are not authorize to submit";

}
