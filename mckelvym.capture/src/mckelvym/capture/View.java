package mckelvym.capture;

import mckelvym.capture.app.RegionCaptureHandler;
import mckelvym.capture.app.Util;

import org.eclipse.swt.SWT;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.ui.PlatformUI;
import org.eclipse.ui.part.ViewPart;

public class View extends ViewPart
{
	public static final String	ID	= "mckelvym.capture.view";

	public View()
	{
	}

	@Override
	public void createPartControl(final Composite parent)
	{
		parent.setLayout(new GridLayout(1, true));

		final Composite composite = new Composite(parent, SWT.NONE);
		composite.setLayoutData(new GridData(SWT.CENTER, SWT.FILL, true, false,
				1, 1));
		composite.setLayout(new GridLayout(3, true));

		final Button btnNewCapture = new Button(composite, SWT.NONE);
		btnNewCapture.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true,
				false, 1, 1));
		btnNewCapture.addSelectionListener(new SelectionAdapter()
		{
			@Override
			public void widgetSelected(final SelectionEvent e)
			{
				PlatformUI.getWorkbench().getActiveWorkbenchWindow().getShell()
						.setAlpha(0);
				Util.runCommand(getSite(), RegionCaptureHandler.COMMAND_ID);
				PlatformUI.getWorkbench().getActiveWorkbenchWindow().getShell()
						.setAlpha(255);
			}
		});
		btnNewCapture.setText("&New Capture");

		final Button btnPreferences = new Button(composite, SWT.NONE);
		btnPreferences.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true,
				false, 1, 1));
		btnPreferences.setText("&Preferences");
		btnPreferences.addSelectionListener(new SelectionAdapter()
		{
			@Override
			public void widgetSelected(final SelectionEvent e)
			{
				Util.runCommand(
						getSite(),
						org.eclipse.ui.IWorkbenchCommandConstants.WINDOW_PREFERENCES);
			}
		});

		final Button btnClose = new Button(composite, SWT.NONE);
		btnClose.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false,
				1, 1));
		btnClose.setText("&Close");
		btnClose.addSelectionListener(new SelectionAdapter()
		{
			@Override
			public void widgetSelected(final SelectionEvent e)
			{
				PlatformUI.getWorkbench().close();
			}
		});
	}

	@Override
	public void setFocus()
	{
	}
}
