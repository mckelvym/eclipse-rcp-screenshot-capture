/**
 * 
 */
package mckelvym.capture.app;

import mckelvym.capture.Activator;

/**
 * @author mckelvym
 * 
 */
public interface IConstants
{

	/**
	 * Not the same as plugin id, but used to uniquely identify this plugin.
	 */
	public static final String	PLUGIN_IDENTIFIER					= Activator.PLUGIN_ID;
	public static final String	PLUGIN_NAME							= "Screenshot Tool";
	/**
	 * Message to show to the user if there are no available views to capture.
	 */
	public static final String	MESSAGE_NO_VIEWS_AVAILABLE			= "No views available for mckelvym.capture.";
	/**
	 * File extension for captured images.
	 */
	public static final String	FILE_EXTENSION						= ".png";
	/**
	 * Integer representation of the minimum percent value for initial window
	 * scale in preferences.
	 */
	public static final int		CROPREGIONWINDOW_INITIAL_SCALE_MIN	= 5;
	/**
	 * Integer representation of the maximum percent value for initial window
	 * scale in preferences.
	 */
	public static final int		CROPREGIONWINDOW_INITIAL_SCALE_MAX	= 200;
}
