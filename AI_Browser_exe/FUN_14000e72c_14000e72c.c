// FUN_14000e72c @ 14000e72c

undefined8 *
FUN_14000e72c(undefined8 param_1,undefined8 *param_2,undefined8 *param_3,short *param_4,
             longlong param_5)

{
  longlong *plVar1;
  int *piVar2;
  short *psVar3;
  undefined8 uVar4;
  short sVar5;
  
  if (param_5 != 0) {
    plVar1 = (longlong *)param_3[1];
    do {
      if (plVar1 == (longlong *)0x0) {
LAB_14000e7aa:
        *(undefined1 *)param_3 = 1;
      }
      else {
        sVar5 = *param_4;
        if ((*(longlong *)plVar1[8] == 0) || (piVar2 = (int *)plVar1[0xb], *piVar2 < 1)) {
          sVar5 = (**(code **)(*plVar1 + 0x18))(plVar1,sVar5);
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar1[8];
          *(short **)plVar1[8] = psVar3 + 1;
          *psVar3 = sVar5;
        }
        if (sVar5 == -1) goto LAB_14000e7aa;
      }
      param_4 = param_4 + 1;
      param_5 = param_5 + -1;
    } while (param_5 != 0);
  }
  uVar4 = param_3[1];
  *param_2 = *param_3;
  param_2[1] = uVar4;
  return param_2;
}

