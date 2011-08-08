package mckelvym.capture;

import org.eclipse.core.runtime.Platform;
import org.eclipse.jface.action.ICoolBarManager;
import org.eclipse.jface.action.IMenuManager;
import org.eclipse.jface.action.MenuManager;
import org.eclipse.ui.IWorkbenchActionConstants;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.actions.ActionFactory;
import org.eclipse.ui.actions.ActionFactory.IWorkbenchAction;
import org.eclipse.ui.application.ActionBarAdvisor;
import org.eclipse.ui.application.IActionBarConfigurer;

/**
 * An action bar advisor is responsible for creating, adding, and disposing of
 * the actions added to a workbench window. Each window will be populated with
 * new actions.
 */
public class ApplicationActionBarAdvisor extends ActionBarAdvisor
{

	private IWorkbenchAction	preferencesAction;
	private IWorkbenchAction	aboutAction;
	private IWorkbenchAction	helpSearchAction;
	private IWorkbenchAction	helpAction;

	public ApplicationActionBarAdvisor(final IActionBarConfigurer configurer)
	{
		super(configurer);
	}

	@Override
	protected void fillCoolBar(final ICoolBarManager coolBar)
	{

	}

	@Override
	protected void fillMenuBar(final IMenuManager menuBar)
	{

		final MenuManager helpMenu = new MenuManager("&Help",
				IWorkbenchActionConstants.M_HELP);
		if (Platform.getOS().equals(Platform.OS_MACOSX))
		{
			helpMenu.add(preferencesAction);
		}
		helpMenu.add(helpSearchAction);
		helpMenu.add(helpAction);
		helpMenu.add(aboutAction);

		menuBar.add(helpMenu);
	}

	@Override
	protected void makeActions(final IWorkbenchWindow window)
	{
		preferencesAction = ActionFactory.PREFERENCES.create(window);
		helpSearchAction = ActionFactory.HELP_SEARCH.create(window);
		helpAction = ActionFactory.HELP_CONTENTS.create(window);
		aboutAction = ActionFactory.ABOUT.create(window);
		register(preferencesAction);
		register(helpSearchAction);
		register(helpAction);
		register(aboutAction);

	}

}
