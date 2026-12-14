// FUN_140001ef0 @ 140001ef0

void FUN_140001ef0(longlong *param_1,longlong *param_2)

{
  for (; param_1 != param_2; param_1 = param_1 + 4) {
    FID_conflict__Tidy_deallocate(param_1);
  }
  return;
}

