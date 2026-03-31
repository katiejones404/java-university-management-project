package model.backtracking;

import java.util.Iterator;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Stack;

public class Backtracking {
  public static <S, A extends BacktrackingAction<S>> Optional<S> solve(
      S start, Predicate<S> isSuccess, Function<S, Iterator<A>> successors) {
    Stack<Iterator<A>> actionsToApply = new Stack<>();
    Stack<A> appliedActionStack = new Stack<>();
    S state = start;

    actionsToApply.push(successors.apply(state));

    while (!actionsToApply.empty()) {
      Iterator<A> actions = actionsToApply.peek();
      if (!actions.hasNext()) {
        if (appliedActionStack.isEmpty()) return Optional.empty();
        state = appliedActionStack.pop().undo(state);
        actionsToApply.pop();
        continue;
      }
      A action = actions.next();
      if (!action.isValid(state)) continue;

      state = action.execute(state);
      if (isSuccess.test(state))
        return Optional.of(state);

      appliedActionStack.push(action);
      actionsToApply.push(successors.apply(state));
    }
      
    return Optional.empty();
  }
}
