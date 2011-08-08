/**
 * 
 */
package mckelvym.capture.preferences;

import mckelvym.capture.app.IConstants;

/**
 * Preference keys and default values for this extension.
 * 
 * @author mckelvym
 * 
 */
public interface IExtensionPrefs
{
	/**
	 * Default save location.
	 */
	public static final String	SAVE_DIRECTORY_ID							= IConstants.PLUGIN_IDENTIFIER
																					+ ".SaveDirectory";
	public static final String	SAVE_DIRECTORY_DEFAULTVALUE					= System.getProperty("user.home");

	/**
	 * Format for the date portion of saved files.
	 */
	public static final String	FILE_DATEFORMAT_ID							= IConstants.PLUGIN_IDENTIFIER
																					+ ".FileDateFormat";
	public static final String	FILE_DATEFORMAT_DEFAULTVALUE				= "yyyy-MM-dd hh.mm.ss a";

	/**
	 * Prefix for saved files.
	 */
	public static final String	FILE_PREFIX_ID								= IConstants.PLUGIN_IDENTIFIER
																					+ ".FilePrefix";
	public static final String	FILE_PREFIX_DEFAULTVALUE					= "Capture ";

	/**
	 * Show information dialog after successful save.
	 */
	public static final String	SHOW_INFO_DIALOG_ID							= IConstants.PLUGIN_IDENTIFIER
																					+ ".ShowInfoDialog";
	public static final Boolean	SHOW_INFO_DIALOG_DEFAULTVALUE				= true;

	/**
	 * Integer value representing a percent. This value is the scaled window
	 * size as a percent of desktop size.
	 */
	public static final String	CROPREGIONWINDOW_INITIAL_SCALE_ID			= IConstants.PLUGIN_IDENTIFIER
																					+ ".CropRegionWindowInitialScale";
	public static final Integer	CROPREGIONWINDOW_INITIAL_SCALE_DEFAULTVALUE	= 30;

}
