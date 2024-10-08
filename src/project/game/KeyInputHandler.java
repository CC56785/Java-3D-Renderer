package project.game;

import javax.swing.AbstractAction;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

/**
 * Has a static method to check if a specific key (defined in its AbstractKeys enum) is currently being pressed.
 */
public class KeyInputHandler {
	private static final Map<AbstractKeys, Boolean> keyIsPressed = new HashMap<>();

	public void initialize(JPanel panel) {
		for (AbstractKeys abstractKey : AbstractKeys.values()) {
			keyIsPressed.put(abstractKey, false);
			addKey(panel, abstractKey, false);
			addKey(panel, abstractKey, true);
		}
	}

	private void addKey(JPanel panel, AbstractKeys abstractKey, boolean onKeyRelease) {
		String actionMapKey = abstractKey + String.valueOf(onKeyRelease);
		panel.getInputMap().put(KeyStroke.getKeyStroke(abstractKey.keyCode, 0, onKeyRelease), actionMapKey);
		panel.getActionMap().put(actionMapKey, new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				keyIsPressed.put(abstractKey, !onKeyRelease);
			}
		});
	}

	public static boolean keyIsPressed(AbstractKeys abstractKey) {
		return keyIsPressed.get(abstractKey);
	}

	public enum AbstractKeys {
		MOVE_CAMERA_FORWARDS(KeyEvent.VK_W),
		MOVE_CAMERA_BACKWARDS(KeyEvent.VK_S),
		MOVE_CAMERA_RIGHT(KeyEvent.VK_D),
		MOVE_CAMERA_LEFT(KeyEvent.VK_A),
		MOVE_CAMERA_UP(KeyEvent.VK_SPACE),
		MOVE_CAMERA_DOWN(KeyEvent.VK_Y),
		MOVE_OBJECT_FORWARDS(KeyEvent.VK_U),
		MOVE_OBJECT_BACKWARDS(KeyEvent.VK_J),
		MOVE_OBJECT_RIGHT(KeyEvent.VK_K),
		MOVE_OBJECT_LEFT(KeyEvent.VK_H),
		MOVE_OBJECT_UP(KeyEvent.VK_UP),
		MOVE_OBJECT_DOWN(KeyEvent.VK_DOWN),
		ROTATE_OBJECT_FORWARDS(KeyEvent.VK_L),
		ROTATE_OBJECT_BACKWARDS(KeyEvent.VK_O),
		ROTATE_OBJECT_RIGHT(KeyEvent.VK_RIGHT),
		ROTATE_OBJECT_LEFT(KeyEvent.VK_LEFT),
		ROTATE_OBJECT_UP(KeyEvent.VK_I),
		ROTATE_OBJECT_DOWN(KeyEvent.VK_Z),
		PAUSE(KeyEvent.VK_P),
		ESCAPE(KeyEvent.VK_ESCAPE);

		private final int keyCode;

		AbstractKeys(int keyCode) {
			this.keyCode = keyCode;
		}
	}
}
