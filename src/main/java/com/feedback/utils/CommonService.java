package com.feedback.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.SendFailedException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CommonService {

	SimpleDateFormat sdfr = new SimpleDateFormat("yyyy-MM-dd");

	public SimpleDateFormat getDateFormat() {
		return sdfr;
	}

	public boolean isEmptyString(String str) {
		return str == null || str.isEmpty();
	}

	@Value("${mail.username}")
	private String username;

	@Value("${mail.password}")
	private String password;

	private static ClassLoader classLoader = new CommonService().getClass().getClassLoader();

	public String convertDateFormat(String date, String srcFmt, String targetFmt) throws ParseException {
		SimpleDateFormat from = new SimpleDateFormat(srcFmt);
		SimpleDateFormat to = new SimpleDateFormat(targetFmt);
		Date srcDate = from.parse(date);
		String targetDate = to.format(srcDate);
		return targetDate;
	}

	public String readFileData(String filepath) throws IOException, Exception {

		String content = null;
		File file = null;
		StringBuilder fileContentBuilder = null;
		BufferedReader reader = null;
		InputStreamReader streamReader = null;
		FileInputStream inputStream = null;
		try {
			file = new File(filepath);
			if (file.exists()) {
				inputStream = new FileInputStream(file);
				streamReader = new InputStreamReader(inputStream, Charset.forName("UTF-8"));
				reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF8"));

				fileContentBuilder = new StringBuilder();
				while ((content = reader.readLine()) != null) {
					fileContentBuilder.append(content);
				}

				if (fileContentBuilder != null) {
					content = new String();
					content = fileContentBuilder.toString();
				}
			}
		} finally {
			if (reader != null) {
				reader.close();
				reader = null;
			}
			if (streamReader != null) {
				streamReader.close();
				streamReader = null;
			}
			if (inputStream != null) {
				inputStream.close();
				inputStream = null;
			}

			if (fileContentBuilder != null) {
				fileContentBuilder.delete(0, fileContentBuilder.length());
				fileContentBuilder = null;
			}

			file = null;
		}
		return content;
	}

	public void writeFile(String filepath, String contents) throws IOException, Exception {

		File file = null;
		FileOutputStream outputStream = null;
		OutputStreamWriter streamWriter = null;
		try {
			file = new File(filepath);
			if (!file.exists()) {
				file.createNewFile();
			}

			outputStream = new FileOutputStream(file, false);
			streamWriter = new OutputStreamWriter(outputStream, "UTF-8");

			streamWriter.write(contents);
		} finally {
			if (streamWriter != null) {
				streamWriter.close();
				streamWriter = null;
			}
			if (outputStream != null) {
				outputStream.close();
				outputStream = null;
			}
			file = null;

		}
	}

	/**
	 * Check for the existence of the file in given path. If it is not present
	 * there, restore it from the backup path.
	 * 
	 * @param filepath The original path of the file
	 * @throws HibernateException
	 * @throws IOException
	 * @throws Exception
	 */
	public void restoreCustomFormFiles(String filepath) throws HibernateException, IOException, Exception {
		// String src = null;
		/*
		 * File file = new File(filepath); if (filepath.endsWith("json")) { src =
		 * Constants.BACKUP_PATH_JSON + file.getName(); } else { src =
		 * Constants.BACKUP_PATH_HTML + file.getName(); } if (!file.exists()) {
		 * writeFile(filepath, readFileData(src)); }
		 */
	}

	/**
	 * if data is present then we will get true
	 * 
	 * @param data
	 * @return
	 */
	public boolean emptyCheck(String data) {
		if (data != null && !data.isEmpty()) {
			return true;
		}
		return false;
	}

	/**
	 * Load the JSON data from the JSON file from path specified in parameter and
	 * map it to {@link UserFormInfoBean}.
	 * 
	 * @param jsonPath The path to JSON file
	 * @return Object of {@link UserFormInfoBean}
	 * @throws HibernateException
	 * @throws IOException
	 * @throws Exception
	 */
//	public UserFormInfoBean getJsonContent(String jsonData) throws HibernateException, IOException, Exception {
//		return new Gson().fromJson(jsonData, UserFormInfoBean.class);
//	}

	/**
	 * For sending mail
	 * 
	 * @param sendTo  - person who want send mail
	 * @param subject - subject of the mail
	 * @param message - message what we wasnt to send the person.
	 * @return
	 */
	public boolean sendMail(String sendTo, String subject, String message) {
		boolean successSend = false;
		try {
			Properties props = new Properties();
			props.put("mail.smtp.host", "true");
			props.put("mail.smtp.starttls.enable", "true");
			props.put("mail.smtp.host", "smtp.gmail.com");
			props.put("mail.smtp.port", "587");
			props.put("mail.smtp.auth", "true");

			Session session = Session.getInstance(props, new javax.mail.Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(username, password);
				}
			});

			// Creating a Message object to set the email content
			MimeMessage msg = new MimeMessage(session);
			// Storing the comma seperated values to email addresses
			String to = sendTo;
			InternetAddress[] address = InternetAddress.parse(to, true);
			msg.setRecipients(Message.RecipientType.TO, address);
			msg.setSubject(subject);
			msg.setSentDate(new Date());
			msg.setText(message, "utf-8", "html");
			msg.setHeader("XPriority", "1");
			Transport.send(msg);
		} catch (SendFailedException mex) {
			System.out.println("Unable to send an email" + mex);
			successSend = true;
			mex.printStackTrace();
		} catch (MessagingException e) {
			System.out.println("Unable to send an email");
			successSend = true;
			e.printStackTrace();
		}
		return successSend;
	}

	public boolean isGmailAddress(String emailAddress) {
		String expression = "^[\\w.+\\-]+@gmail\\.com$";
		CharSequence inputStr = emailAddress;
		Pattern pattern = Pattern.compile(expression, Pattern.CASE_INSENSITIVE);
		Matcher matcher = pattern.matcher(inputStr);
		return matcher.matches();
	}

	public static String fileContentByCLassLoader(String path) {
		String content = null;
		try {

			File file = new File(classLoader.getResource(path).getFile());
			content = new String(Files.readAllBytes(file.toPath()));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return content;

	}

	/**
	 * This method will minus and plus the date
	 * 
	 * @return date
	 */
	public String dateMinusWithMonths(int months) {
		Date referenceDate = new Date();
		Calendar c = Calendar.getInstance();
		c.setTime(referenceDate);
		c.add(Calendar.MONTH, -months);
		return sdfr.format(c.getTime());
	}

	public String datePlusWithMonths(String responseDate, int months) {
		Date referenceDate;
		try {
			referenceDate = sdfr.parse(responseDate);
			Calendar c = Calendar.getInstance();
			c.setTime(referenceDate);
			c.add(Calendar.MONTH, +months);
			return sdfr.format(c.getTime());
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;

	}

	public String getMonthForInt(int num) {
		String month = "wrong";
		DateFormatSymbols dfs = new DateFormatSymbols();
		String[] months = dfs.getMonths();
		if (num >= 0 && num <= 11) {
			month = months[num];
		}
		return month;
	}
}
