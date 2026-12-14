// FUN_140001e3c @ 140001e3c

longlong *
FUN_140001e3c(undefined8 *param_1,undefined8 *param_2,longlong param_3,undefined8 param_4)

{
  longlong *plVar1;
  longlong *plVar2;
  longlong *plVar3;
  
  plVar3 = (longlong *)*param_1;
  if (*(char *)((longlong)param_2 + 0x19) == '\0') {
    plVar1 = (longlong *)FUN_140026798(0x38);
    FUN_140002f90(plVar1 + 4,param_2 + 4);
    *plVar1 = (longlong)plVar3;
    plVar1[2] = (longlong)plVar3;
    *(undefined2 *)(plVar1 + 3) = 0;
    plVar1[1] = param_3;
    *(undefined1 *)(plVar1 + 3) = *(undefined1 *)(param_2 + 3);
    if (*(char *)((longlong)plVar3 + 0x19) != '\0') {
      plVar3 = plVar1;
    }
    plVar2 = FUN_140001e3c(param_1,(undefined8 *)*param_2,(longlong)plVar1,param_4);
    *plVar1 = (longlong)plVar2;
    plVar2 = FUN_140001e3c(param_1,(undefined8 *)param_2[2],(longlong)plVar1,param_4);
    plVar1[2] = (longlong)plVar2;
  }
  return plVar3;
}

