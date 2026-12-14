// FUN_140002124 @ 140002124

void FUN_140002124(undefined8 param_1,undefined8 param_2,longlong *param_3)

{
  longlong *plVar1;
  char cVar2;
  longlong *plVar3;
  
  cVar2 = *(char *)((longlong)param_3 + 0x19);
  while (cVar2 == '\0') {
    FUN_140002124(param_1,param_2,(longlong *)param_3[2]);
    plVar3 = (longlong *)*param_3;
    plVar1 = param_3 + 5;
    FUN_1400020b8(plVar1,plVar1,*(longlong **)(*plVar1 + 8));
    thunk_FUN_14002d0c8((LPVOID)*plVar1);
    thunk_FUN_14002d0c8(param_3);
    param_3 = plVar3;
    cVar2 = *(char *)((longlong)plVar3 + 0x19);
  }
  return;
}

