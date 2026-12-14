// FUN_14000436c @ 14000436c

longlong * FUN_14000436c(longlong *param_1,uint param_2)

{
  longlong *plVar1;
  
  plVar1 = param_1 + 2;
  FUN_1400020b8(plVar1,plVar1,*(longlong **)(*plVar1 + 8));
  thunk_FUN_14002d0c8((LPVOID)*plVar1);
  FUN_140002124(param_1,param_1,*(longlong **)(*param_1 + 8));
  thunk_FUN_14002d0c8((LPVOID)*param_1);
  if ((param_2 & 1) != 0) {
    thunk_FUN_14002d0c8(param_1);
  }
  return param_1;
}

