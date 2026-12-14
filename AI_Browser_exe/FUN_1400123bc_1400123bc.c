// FUN_1400123bc @ 1400123bc

undefined2 FUN_1400123bc(longlong *param_1)

{
  int *piVar1;
  longlong *plVar2;
  short *psVar3;
  short sVar4;
  undefined2 uVar5;
  
  if (*(longlong *)param_1[7] != 0) {
    piVar1 = (int *)param_1[10];
    if (1 < *piVar1) {
      *piVar1 = *piVar1 + -1;
      plVar2 = (longlong *)param_1[7];
      *plVar2 = *plVar2 + 2;
      return *(undefined2 *)*plVar2;
    }
    if (0 < *piVar1) {
      *piVar1 = *piVar1 + -1;
      psVar3 = *(short **)param_1[7];
      *(short **)param_1[7] = psVar3 + 1;
      sVar4 = *psVar3;
      goto LAB_14001240e;
    }
  }
  sVar4 = (**(code **)(*param_1 + 0x38))();
LAB_14001240e:
  uVar5 = 0xffff;
  if (sVar4 != -1) {
    if ((*(undefined2 **)param_1[7] == (undefined2 *)0x0) || (*(int *)param_1[10] < 1)) {
      uVar5 = (**(code **)(*param_1 + 0x30))(param_1);
    }
    else {
      uVar5 = **(undefined2 **)param_1[7];
    }
  }
  return uVar5;
}

