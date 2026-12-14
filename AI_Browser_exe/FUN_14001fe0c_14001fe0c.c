// FUN_14001fe0c @ 14001fe0c

void FUN_14001fe0c(undefined8 *param_1)

{
  longlong *plVar1;
  
  plVar1 = (longlong *)*param_1;
  if (plVar1 != (longlong *)0x0) {
    if ((HMODULE)plVar1[4] != (HMODULE)0x0) {
      FUN_14001e578((HMODULE)plVar1[4]);
    }
    FID_conflict__Tidy_deallocate(plVar1);
    thunk_FUN_14002d0c8(plVar1);
  }
  return;
}

