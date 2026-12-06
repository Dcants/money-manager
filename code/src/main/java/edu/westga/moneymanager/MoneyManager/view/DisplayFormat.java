package edu.westga.moneymanager.MoneyManager.view;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javafx.util.StringConverter;

/**
 * Formats transaction values so they read nicely in the windows, e.g.
 * SIDE_HUSTLE becomes "Side Hustle" and 1250.5 becomes "$1,250.50".
 * 
 * @author Demetrius McCants
 * @version 1.0
 */
public final class DisplayFormat {
	private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

	private DisplayFormat() {
	}

	/**
	 * Formats an amount of money.
	 * 
	 * @param amount the amount to format.
	 * @precondition none.
	 * @return the amount as dollars, e.g. "$1,250.50".
	 */
	public static String formatMoney(double amount) {
		return String.format("$%,.2f", amount);
	}

	/**
	 * Formats a date and time.
	 * 
	 * @param dateTime the date and time to format.
	 * @precondition dateTime cannot be null.
	 * @return the date and time, e.g. "12/06/2026 03:27 PM".
	 */
	public static String formatDateTime(LocalDateTime dateTime) {
		return dateTime.format(DATE_TIME_FORMAT);
	}

	/**
	 * Formats an enum constant as readable words.
	 * 
	 * @param value the enum constant to format.
	 * @precondition value cannot be null.
	 * @return the constant as words, e.g. "Side Hustle" for SIDE_HUSTLE.
	 */
	public static String formatEnum(Enum<?> value) {
		StringBuilder result = new StringBuilder();
		for (String word : value.name().toLowerCase().split("_")) {
			if (result.length() > 0) {
				result.append(" ");
			}
			result.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
		}
		return result.toString();
	}

	/**
	 * Makes a converter that shows an enum's constants as readable words in a
	 * ComboBox.
	 * 
	 * @param <T>      the enum type.
	 * @param enumType the class of the enum, e.g. Category.class.
	 * @precondition enumType cannot be null.
	 * @return a converter between the enum's constants and their readable words.
	 */
	public static <T extends Enum<T>> StringConverter<T> enumConverter(Class<T> enumType) {
		return new StringConverter<T>() {
			@Override
			public String toString(T value) {
				if (value == null) {
					return "";
				}
				return formatEnum(value);
			}

			@Override
			public T fromString(String text) {
				for (T constant : enumType.getEnumConstants()) {
					if (formatEnum(constant).equals(text)) {
						return constant;
					}
				}
				return null;
			}
		};
	}

}