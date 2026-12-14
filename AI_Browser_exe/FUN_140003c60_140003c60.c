// FUN_140003c60 @ 140003c60

void FUN_140003c60(longlong *param_1)

{
  longlong *plVar1;
  
  plVar1 = param_1 + 2;
  FUN_1400020b8(plVar1,plVar1,*(longlong **)(*plVar1 + 8));
  thunk_FUN_14002d0c8((LPVOID)*plVar1);
  FUN_140002124(param_1,param_1,*(longlong **)(*param_1 + 8));
  thunk_FUN_14002d0c8((LPVOID)*param_1);
  return;
}

