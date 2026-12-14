// FUN_140012a24 @ 140012a24

longlong FUN_140012a24(longlong *param_1,undefined8 *param_2,ulonglong param_3)

{
  longlong lVar1;
  ulonglong uVar2;
  int iVar3;
  ulonglong uVar4;
  
  if (param_1[0xd] != 0) {
    lVar1 = FUN_140012ae4(param_1,param_2,param_3);
    return lVar1;
  }
  if (*(undefined8 **)param_1[8] == (undefined8 *)0x0) {
    iVar3 = 0;
  }
  else {
    iVar3 = *(int *)param_1[0xb];
  }
  uVar4 = param_3;
  if (0 < (longlong)param_3) {
    if (0 < iVar3) {
      uVar2 = (longlong)iVar3;
      if ((longlong)param_3 < (longlong)iVar3) {
        uVar2 = param_3;
      }
      FUN_140027850(*(undefined8 **)param_1[8],param_2,uVar2);
      param_2 = (undefined8 *)((longlong)param_2 + uVar2);
      uVar4 = param_3 - uVar2;
      *(int *)param_1[0xb] = *(int *)param_1[0xb] - (int)uVar2;
      *(longlong *)param_1[8] = *(longlong *)param_1[8] + (longlong)(int)uVar2;
      if ((longlong)uVar4 < 1) goto LAB_140012ac4;
    }
    if (param_1[0x10] != 0) {
      uVar2 = FUN_140034e70(param_2,1,uVar4,param_1[0x10]);
      uVar4 = uVar4 - uVar2;
    }
  }
LAB_140012ac4:
  return param_3 - uVar4;
}

