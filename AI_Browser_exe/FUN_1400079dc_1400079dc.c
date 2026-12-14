// FUN_1400079dc @ 1400079dc

longlong FUN_1400079dc(longlong *param_1,short *param_2,longlong param_3)

{
  int *piVar1;
  longlong lVar2;
  short sVar3;
  int iVar4;
  longlong lVar5;
  longlong lVar6;
  ulonglong uVar7;
  
  for (lVar6 = param_3; 0 < lVar6; lVar6 = lVar6 + lVar2) {
    if (*(undefined8 **)param_1[7] == (undefined8 *)0x0) {
      iVar4 = 0;
    }
    else {
      iVar4 = *(int *)param_1[10];
    }
    if (iVar4 < 1) {
      sVar3 = (**(code **)(*param_1 + 0x38))(param_1);
      if (sVar3 == -1) break;
      *param_2 = sVar3;
      lVar2 = -1;
      uVar7 = 2;
    }
    else {
      lVar5 = lVar6;
      if (iVar4 <= lVar6) {
        lVar5 = (longlong)iVar4;
      }
      uVar7 = lVar5 * 2;
      FUN_140027850((undefined8 *)param_2,*(undefined8 **)param_1[7],uVar7);
      piVar1 = (int *)param_1[10];
      lVar2 = -lVar5;
      *piVar1 = *piVar1 - (int)lVar5;
      *(longlong *)param_1[7] = *(longlong *)param_1[7] + (longlong)(int)lVar5 * 2;
    }
    param_2 = (short *)((longlong)param_2 + uVar7);
  }
  return param_3 - lVar6;
}

