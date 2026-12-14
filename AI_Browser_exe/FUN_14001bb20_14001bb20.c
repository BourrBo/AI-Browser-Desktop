// FUN_14001bb20 @ 14001bb20

void FUN_14001bb20(undefined8 *param_1,undefined *param_2,undefined8 param_3,undefined8 param_4)

{
  BOOL BVar1;
  longlong lVar2;
  uint uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  FUN_14001ba90(0x140056cf8,*param_1,param_3,param_4);
  uVar3 = 0;
  if (0 < *(int *)(param_1 + 1)) {
    lVar2 = 0;
    do {
      FUN_14001ba90(0x140056d08,(ulonglong)uVar3,*(undefined8 *)(param_1[2] + lVar2),param_4);
      uVar3 = uVar3 + 1;
      lVar2 = lVar2 + 8;
    } while ((int)uVar3 < *(int *)(param_1 + 1));
  }
  uVar3 = 0;
  if (0 < *(int *)((longlong)param_1 + 0xc)) {
    lVar2 = 0;
    do {
      uVar5 = *(undefined8 *)(lVar2 + param_1[4]);
      uVar4 = *(undefined8 *)(param_1[3] + lVar2);
      FUN_14001ba90(0x140056d20,(ulonglong)uVar3,uVar4,uVar5);
      uVar3 = uVar3 + 1;
      lVar2 = lVar2 + 8;
    } while ((int)uVar3 < *(int *)((longlong)param_1 + 0xc));
    uVar3 = 0;
    if (0 < *(int *)((longlong)param_1 + 0xc)) {
      lVar2 = 0;
      do {
        BVar1 = SetEnvironmentVariableW
                          (*(LPCWSTR *)(lVar2 + param_1[3]),*(LPCWSTR *)(lVar2 + param_1[4]));
        if (BVar1 == 0) {
          FUN_14001ba90(0x140056d38,(ulonglong)uVar3,uVar4,uVar5);
        }
        uVar3 = uVar3 + 1;
        lVar2 = lVar2 + 8;
      } while ((int)uVar3 < *(int *)((longlong)param_1 + 0xc));
    }
  }
  (*(code *)param_2)(*(undefined4 *)(param_1 + 1),param_1[2],0,0,0,0,&DAT_14005557d,&DAT_14005557d,
                     &DAT_140056d5c,&DAT_140056d5c,0,0,0,0);
  return;
}

