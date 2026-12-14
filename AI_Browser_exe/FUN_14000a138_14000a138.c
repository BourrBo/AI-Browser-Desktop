// FUN_14000a138 @ 14000a138

longlong * FUN_14000a138(longlong *param_1)

{
  longlong *plVar1;
  int *piVar2;
  short *psVar3;
  short sVar4;
  undefined1 uVar5;
  
  uVar5 = 0;
  plVar1 = (longlong *)*param_1;
  if (plVar1 != (longlong *)0x0) {
    if ((*(longlong *)plVar1[7] == 0) || (piVar2 = (int *)plVar1[10], *piVar2 < 1)) {
      sVar4 = (**(code **)(*plVar1 + 0x38))();
    }
    else {
      *piVar2 = *piVar2 + -1;
      psVar3 = *(short **)plVar1[7];
      *(short **)plVar1[7] = psVar3 + 1;
      sVar4 = *psVar3;
    }
    if (sVar4 != -1) goto LAB_14000a18a;
  }
  *param_1 = 0;
  uVar5 = 1;
LAB_14000a18a:
  *(undefined1 *)(param_1 + 1) = uVar5;
  return param_1;
}

