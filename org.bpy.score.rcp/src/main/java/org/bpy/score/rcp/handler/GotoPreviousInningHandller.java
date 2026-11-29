/*
 * European Scoring Tool For Baseball
 * Copyright (C) 2020  Patrick BRIAND
 * 
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 */
package org.bpy.score.rcp.handler;

import java.util.Optional;

import org.bpy.score.game.game.Action;
import org.bpy.score.game.game.Actions;
import org.bpy.score.game.game.HalfInning;
import org.bpy.score.game.game.SubstitutionEvent;
import org.bpy.score.rcp.utils.MultipageEditorUtils;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.nodemodel.ILeafNode;
import org.eclipse.xtext.ui.editor.XtextEditor;

/**
 * Handler which allows to move the cursor at the previous half inning 
 * in the active game editor.
 * 
 * @author Patrick BRIAND
 *
 */
public class GotoPreviousInningHandller extends AbstractNavigationHandler {

   @Override
   public boolean isEnabled() {
      Optional<EObject> currentElement = MultipageEditorUtils.getObjectAtCursor();
      
      if (currentElement.isPresent()) {
         Optional<HalfInning> nextHalfInning = getPreviousIndexof(currentElement.get());
         return (nextHalfInning.isPresent());
      }
      return false;
   }

   @Override
   public boolean isHandled() {
      return true;
   }

   @Override
   protected void doExecute(XtextEditor editor, EObject element, ILeafNode leaf) {
      Optional<HalfInning> nextHalfInning = getPreviousIndexof(element); 
      if (nextHalfInning.isPresent()) {
         moveCursor(nextHalfInning.get());
      }
   }

   /**
    * Compute the previous half inning.
    * 
    * @param currentElement Starting point of the search
    * @return Reference on the next inning
    */
   private Optional<HalfInning> getPreviousIndexof(EObject currentElement) {
      
      if (currentElement instanceof HalfInning currentHalfInnning) {

         Actions actions = (Actions) currentHalfInnning.eContainer();
         int index = actions.getHalfInnings().indexOf(currentHalfInnning);
         return Optional.ofNullable(actions.getHalfInnings().get(index-1));
         
      } else if (currentElement instanceof Action currentAction) { 
         HalfInning currentHalfInnning = (HalfInning) currentAction.eContainer() ;

         Actions actions = (Actions) currentHalfInnning.eContainer();
         int index = actions.getHalfInnings().indexOf(currentHalfInnning);
         
         return Optional.ofNullable(actions.getHalfInnings().get(index-1));

      } else if (currentElement instanceof SubstitutionEvent currentSubstitution) { 
         HalfInning currentHalfInnning = (HalfInning) currentSubstitution.eContainer() ;

         Actions actions = (Actions) currentHalfInnning.eContainer();
         int index = actions.getHalfInnings().indexOf(currentHalfInnning);

         return Optional.ofNullable(actions.getHalfInnings().get(index-1));
     }   

     return Optional.empty();
   }
}
