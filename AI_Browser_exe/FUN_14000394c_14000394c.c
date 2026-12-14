// FUN_14000394c @ 14000394c

void FUN_14000394c(undefined8 *param_1)

{
  longlong *plVar1;
  
  plVar1 = (longlong *)param_1[1];
  if (plVar1 != (longlong *)0x0) {
    FUN_1400020b8(plVar1,*param_1,*(longlong **)(*plVar1 + 8));
    thunk_FUN_14002d0c8((LPVOID)*plVar1);
  }
  return;
}

