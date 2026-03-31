package model.backtracking;

public interface BacktrackingAction<T> {
  T execute(T state);
  T undo(T state);
  boolean isValid(T state);
}
