/**
 * 
 */
package mckelvym.capture.app;

import java.util.List;

import mckelvym.capture.preferences.IExtensionPrefs;

import org.apache.log4j.Logger;
import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.commands.ExecutionException;
import org.eclipse.core.commands.NotEnabledException;
import org.eclipse.core.commands.NotHandledException;
import org.eclipse.core.commands.common.NotDefinedException;
import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.ui.IWorkbenchPartSite;
import org.eclipse.ui.PlatformUI;
import org.eclipse.ui.commands.ICommandService;

/**
 * Screenshot capture extension that provides the ability to save ViewParts, the
 * EverVIEW window, or a selected region of the screen.
 * 
 * @author mckelvym
 * 
 */
public class Util
{
	static final Logger	logger	= Logger.getLogger(Util.class);

	public static Boolean runCommand(final IWorkbenchPartSite p_Site,
			final String p_CommandID)
	{
		final ICommandService service = (ICommandService) p_Site
				.getService(ICommandService.class);
		try
		{
			service.getCommand(p_CommandID).executeWithChecks(
					new ExecutionEvent());
		}
		catch (final ExecutionException e)
		{
			e.printStackTrace();
			return false;
		}
		catch (final NotDefinedException e)
		{
			e.printStackTrace();
			return false;
		}
		catch (final NotEnabledException e)
		{
			e.printStackTrace();
			return false;
		}
		catch (final NotHandledException e)
		{
			e.printStackTrace();
			return false;
		}
		return true;
	}

	/**
	 * Show an error dialog with the given message.
	 * 
	 * @param p_Message
	 */
	public static void setErrorMessage(final String p_Message)
	{
		setMessage(p_Message, SWT.ERROR);
	}

	/**
	 * Show an information dialog with the given message.
	 * 
	 * @param p_Message
	 */
	public static void setInfoMessage(final String p_Message)
	{
		setMessage(p_Message, SWT.OK);
	}

	/**
	 * Show a dialog of the given type.
	 * 
	 * @param p_Message
	 * @param type
	 *            For example: SWT.OK, SWT.ERROR.
	 */
	public static void setMessage(final String p_Message, final int type)
	{
		if (!PlatformUI.getPreferenceStore().getBoolean(
				IExtensionPrefs.SHOW_INFO_DIALOG_ID))
		{
			return;
		}

		final MessageBox mb = new MessageBox(PlatformUI.getWorkbench()
				.getDisplay().getShells()[0], SWT.ICON_INFORMATION | type);
		mb.setText(IConstants.PLUGIN_NAME);
		mb.setMessage(p_Message);
		mb.open();
	}

	/**
	 * Converts to a string suitable for display on a message dialog.
	 * 
	 * @param p_Items
	 * @return
	 */
	public static String toString(final List<String> p_Items)
	{
		String s = "";
		for (final String item : p_Items)
		{
			s += " - " + item + "\n";
		}
		return s;
	}

	/**
	 * 
	 */
	public Util()
	{
		logger.info("Initialized.");
	}

}
