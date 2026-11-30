package com.hiveworkshop.wc3.gui.modeledit.newstuff.actions.tools;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.hiveworkshop.wc3.gui.modeledit.UndoAction;
import com.hiveworkshop.wc3.gui.modeledit.actions.newsys.ModelStructureChangeListener;
import com.hiveworkshop.wc3.mdl.AnimFlag;
import com.hiveworkshop.wc3.mdl.EditableModel;
import com.hiveworkshop.wc3.mdl.Geoset;
import com.hiveworkshop.wc3.mdl.GeosetAnim;

/**
 * Copies a reference geoset's animated visibility to one or more target
 * geosets. Each target receives its own timeline so later edits do not mutate
 * the reference geoset or another target.
 */
public final class CopyGeosetVisibilityAction implements UndoAction {
	private final EditableModel model;
	private final ModelStructureChangeListener structureChangeListener;
	private final List<TargetState> targetStates = new ArrayList<>();

	public CopyGeosetVisibilityAction(final EditableModel model, final Geoset source,
			final Collection<Geoset> targets, final ModelStructureChangeListener structureChangeListener) {
		if (model == null) {
			throw new IllegalArgumentException("model cannot be null");
		}
		if ((source == null) || (source.getVisibilityFlag() == null)) {
			throw new IllegalArgumentException("source geoset must have an animated visibility timeline");
		}
		if (!model.contains(source)) {
			throw new IllegalArgumentException("source geoset must belong to the model");
		}
		if ((targets == null) || targets.isEmpty()) {
			throw new IllegalArgumentException("at least one target geoset is required");
		}
		this.model = model;
		this.structureChangeListener = structureChangeListener == null ? ModelStructureChangeListener.DO_NOTHING
				: structureChangeListener;

		final Set<Geoset> uniqueTargets = new HashSet<>();
		for (final Geoset target : targets) {
			if (target == null) {
				throw new IllegalArgumentException("target geosets cannot contain null");
			}
			if (target == source) {
				throw new IllegalArgumentException("source geoset cannot also be a target");
			}
			if (!model.contains(target)) {
				throw new IllegalArgumentException("target geosets must belong to the model");
			}
			if (uniqueTargets.add(target)) {
				targetStates.add(new TargetState(target, source.getVisibilityFlag()));
			}
		}
	}

	@Override
	public void undo() {
		for (final TargetState state : targetStates) {
			final AnimFlag currentVisibility = state.geosetAnim.getVisibilityFlag();
			state.geosetAnim.setVisibilityFlag(state.oldVisibility);
			if (currentVisibility != null) {
				structureChangeListener.timelineRemoved(state.geosetAnim, currentVisibility);
			}
			if (state.oldVisibility != null) {
				structureChangeListener.timelineAdded(state.geosetAnim, state.oldVisibility);
			}
			if (!state.hadGeosetAnim) {
				model.remove(state.geosetAnim);
				state.target.setGeosetAnim(null);
			}
		}
	}

	@Override
	public void redo() {
		for (final TargetState state : targetStates) {
			if (!model.contains(state.geosetAnim)) {
				model.add(state.geosetAnim);
			}
			state.geosetAnim.setGeoset(state.target);
			state.target.setGeosetAnim(state.geosetAnim);
			final AnimFlag currentVisibility = state.geosetAnim.getVisibilityFlag();
			state.geosetAnim.setVisibilityFlag(state.newVisibility);
			if ((currentVisibility != null) && (currentVisibility != state.newVisibility)) {
				structureChangeListener.timelineRemoved(state.geosetAnim, currentVisibility);
			}
			structureChangeListener.timelineAdded(state.geosetAnim, state.newVisibility);
		}
	}

	@Override
	public String actionName() {
		return "match geoset visibility";
	}

	private static final class TargetState {
		private final Geoset target;
		private final GeosetAnim geosetAnim;
		private final boolean hadGeosetAnim;
		private final AnimFlag oldVisibility;
		private final AnimFlag newVisibility;

		private TargetState(final Geoset target, final AnimFlag sourceVisibility) {
			this.target = target;
			geosetAnim = target.getGeosetAnim() == null ? new GeosetAnim(target) : target.getGeosetAnim();
			hadGeosetAnim = target.getGeosetAnim() != null;
			oldVisibility = geosetAnim.getVisibilityFlag();
			newVisibility = new AnimFlag(sourceVisibility);
		}
	}
}
