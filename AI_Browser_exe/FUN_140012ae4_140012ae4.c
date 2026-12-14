// FUN_140012ae4 @ 140012ae4

longlong FUN_140012ae4(longlong *param_1,undefined8 *param_2,ulonglong param_3)

{
  int *piVar1;
  longlong lVar2;
  int iVar3;
  ulonglong uVar4;
  ulonglong uVar5;
  
  for (uVar4 = param_3; 0 < (longlong)uVar4; uVar4 = uVar4 + lVar2) {
    if (*(undefined8 **)param_1[8] == (undefined8 *)0x0) {
      iVar3 = 0;
    }
    else {
      iVar3 = *(int *)param_1[0xb];
    }
    if (iVar3 < 1) {
      iVar3 = (**(code **)(*param_1 + 0x18))(param_1,*(undefined1 *)param_2);
      if (iVar3 == -1) break;
      lVar2 = -1;
      uVar5 = 1;
    }
    else {
      uVar5 = uVar4;
      if ((longlong)iVar3 <= (longlong)uVar4) {
        uVar5 = (longlong)iVar3;
      }
      FUN_140027850(*(undefined8 **)param_1[8],param_2,uVar5);
      piVar1 = (int *)param_1[0xb];
      lVar2 = -uVar5;
      *piVar1 = *piVar1 - (int)uVar5;
      *(longlong *)param_1[8] = *(longlong *)param_1[8] + (longlong)(int)uVar5;
    }
    param_2 = (undefined8 *)((longlong)param_2 + uVar5);
  }
  return param_3 - uVar4;
}

