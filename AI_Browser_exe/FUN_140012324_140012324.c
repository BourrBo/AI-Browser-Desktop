// FUN_140012324 @ 140012324

uint FUN_140012324(longlong *param_1)

{
  int *piVar1;
  longlong *plVar2;
  byte *pbVar3;
  uint uVar4;
  uint uVar5;
  
  uVar5 = 0xffffffff;
  if (*(longlong *)param_1[7] != 0) {
    piVar1 = (int *)param_1[10];
    if (1 < *piVar1) {
      *piVar1 = *piVar1 + -1;
      plVar2 = (longlong *)param_1[7];
      *plVar2 = *plVar2 + 1;
      return (uint)*(byte *)*plVar2;
    }
    if (0 < *piVar1) {
      *piVar1 = *piVar1 + -1;
      pbVar3 = *(byte **)param_1[7];
      *(byte **)param_1[7] = pbVar3 + 1;
      uVar4 = (uint)*pbVar3;
      goto LAB_14001237f;
    }
  }
  uVar4 = (**(code **)(*param_1 + 0x38))();
LAB_14001237f:
  if (uVar4 != 0xffffffff) {
    if ((*(byte **)param_1[7] == (byte *)0x0) || (*(int *)param_1[10] < 1)) {
      uVar5 = (**(code **)(*param_1 + 0x30))(param_1);
    }
    else {
      uVar5 = (uint)**(byte **)param_1[7];
    }
  }
  return uVar5;
}

