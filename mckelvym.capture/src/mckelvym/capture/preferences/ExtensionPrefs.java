/**
 * 
 */
package mckelvym.capture.preferences;

import org.eclipse.jface.preference.IPreferenceStore;
import org.eclipse.ui.PlatformUI;

/**
 * @author mckelvym
 * 
 */
public class ExtensionPrefs implements IExtensionPrefs
{

	/**
	 * Setup the default values in the preference store.
	 */
	public static void setupDefaults()
	{
		final IPreferenceStore store = PlatformUI.getPreferenceStore();

		store.setDefault(SAVE_DIRECTORY_ID, SAVE_DIRECTORY_DEFAULTVALUE);
		store.setDefault(FILE_DATEFORMAT_ID, FILE_DATEFORMAT_DEFAULTVALUE);
		store.setDefault(FILE_PREFIX_ID, FILE_PREFIX_DEFAULTVALUE);
		store.setDefault(SHOW_INFO_DIALOG_ID, SHOW_INFO_DIALOG_DEFAULTVALUE);
		store.setDefault(CROPREGIONWINDOW_INITIAL_SCALE_ID,
				CROPREGIONWINDOW_INITIAL_SCALE_DEFAULTVALUE);
	}
}
