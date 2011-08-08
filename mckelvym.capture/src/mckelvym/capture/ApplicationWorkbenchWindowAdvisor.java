package mckelvym.capture;

import mckelvym.capture.preferences.ExtensionPrefs;

import org.eclipse.swt.graphics.Point;
import org.eclipse.ui.application.ActionBarAdvisor;
import org.eclipse.ui.application.IActionBarConfigurer;
import org.eclipse.ui.application.IWorkbenchConfigurer;
import org.eclipse.ui.application.IWorkbenchWindowConfigurer;
import org.eclipse.ui.application.WorkbenchWindowAdvisor;

public class ApplicationWorkbenchWindowAdvisor extends WorkbenchWindowAdvisor
{

	public ApplicationWorkbenchWindowAdvisor(
			final IWorkbenchWindowConfigurer configurer)
	{
		super(configurer);
	}

	@Override
	public ActionBarAdvisor createActionBarAdvisor(
			final IActionBarConfigurer configurer)
	{
		return new ApplicationActionBarAdvisor(configurer);
	}

	public String getInitialWindowPerspectiveId()
	{
		return Perspective.ID;
	}

	public void initialize(final IWorkbenchConfigurer configurer)
	{
		configurer.setSaveAndRestore(false);
	}

	@Override
	public void preWindowOpen()
	{
		ExtensionPrefs.setupDefaults();
		final IWorkbenchWindowConfigurer configurer = getWindowConfigurer();
		configurer.setInitialSize(new Point(600, 200));
		configurer.setShowProgressIndicator(true);
		configurer.setShowStatusLine(true);
		configurer.setShowCoolBar(false);
	}

}
