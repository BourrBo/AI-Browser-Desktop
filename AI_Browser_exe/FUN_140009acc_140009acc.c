// FUN_140009acc @ 140009acc

void FUN_140009acc(undefined8 *param_1)

{
  longlong *plVar1;
  
  plVar1 = (longlong *)param_1[1];
  if (plVar1 != (longlong *)0x0) {
    FUN_140002124(plVar1,*param_1,*(longlong **)(*plVar1 + 8));
    thunk_FUN_14002d0c8((LPVOID)*plVar1);
  }
  return;
}

