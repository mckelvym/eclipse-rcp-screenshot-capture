/**
 * 
 */
package mckelvym.capture.preferences;

import mckelvym.capture.app.IConstants;

import org.eclipse.jface.preference.BooleanFieldEditor;
import org.eclipse.jface.preference.DirectoryFieldEditor;
import org.eclipse.jface.preference.FieldEditorPreferencePage;
import org.eclipse.jface.preference.StringFieldEditor;
import org.eclipse.ui.IWorkbench;
import org.eclipse.ui.IWorkbenchPreferencePage;
import org.eclipse.ui.PlatformUI;

/**
 * @author mckelvym
 * 
 */
public class PreferencePage extends FieldEditorPreferencePage implements
		IWorkbenchPreferencePage
{
	public PreferencePage()
	{
		super(GRID);
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * org.eclipse.jface.preference.FieldEditorPreferencePage#createFieldEditors
	 * ()
	 */
	@Override
	protected void createFieldEditors()
	{
		addField(new BooleanFieldEditor(IExtensionPrefs.SHOW_INFO_DIALOG_ID,
				"Show dialog after successful save.", getFieldEditorParent()));
		addField(new StringFieldEditor(IExtensionPrefs.FILE_PREFIX_ID,
				"Filename prefix: ", getFieldEditorParent()));
		addField(new StringFieldEditor(IExtensionPrefs.FILE_DATEFORMAT_ID,
				"Filename date format: ", getFieldEditorParent()));
		addField(new DirectoryFieldEditor(IExtensionPrefs.SAVE_DIRECTORY_ID,
				"Save directory: ", getFieldEditorParent()));
		addField(new mckelvym.capture.controls.PercentScaleFieldEditor(
				IExtensionPrefs.CROPREGIONWINDOW_INITIAL_SCALE_ID,
				"Initial size (% of Desktop): ", getFieldEditorParent(),
				IConstants.CROPREGIONWINDOW_INITIAL_SCALE_MIN,
				IConstants.CROPREGIONWINDOW_INITIAL_SCALE_MAX, 1, 5, true));
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * org.eclipse.ui.IWorkbenchPreferencePage#init(org.eclipse.ui.IWorkbench)
	 */
	@Override
	public void init(final IWorkbench workbench)
	{
		setPreferenceStore(PlatformUI.getPreferenceStore());
	}

}
