// FUN_14002c5a4 @ 14002c5a4

void FUN_14002c5a4(int *param_1,int param_2,int param_3,longlong *param_4,longlong *param_5)

{
  undefined8 *puVar1;
  undefined8 uVar2;
  bool bVar3;
  bool bVar4;
  longlong lVar5;
  int iVar6;
  longlong lVar7;
  longlong local_res8;
  int local_res10;
  
  local_res8 = *(longlong *)(param_1 + 2);
  bVar3 = false;
  bVar4 = false;
  iVar6 = 0;
  lVar5 = local_res8 + -1;
  lVar7 = lVar5;
  local_res10 = param_2;
  if (0 < *param_1) {
    do {
      if (iVar6 == param_2) {
        bVar3 = true;
        lVar5 = local_res8;
      }
      if (iVar6 == param_3) {
        bVar4 = true;
        lVar7 = local_res8;
      }
      if ((bVar3) && (bVar4)) break;
      FUN_14002c4ec((longlong)param_1,&local_res8);
      iVar6 = iVar6 + 1;
    } while (iVar6 < *param_1);
  }
  puVar1 = (undefined8 *)*param_4;
  param_4[1] = lVar5;
  uVar2 = *(undefined8 *)(param_1 + 2);
  *puVar1 = *(undefined8 *)param_1;
  puVar1[1] = uVar2;
  uVar2 = *(undefined8 *)(param_1 + 6);
  puVar1[2] = *(undefined8 *)(param_1 + 4);
  puVar1[3] = uVar2;
  puVar1 = (undefined8 *)*param_5;
  param_5[1] = lVar7;
  uVar2 = *(undefined8 *)(param_1 + 2);
  *puVar1 = *(undefined8 *)param_1;
  puVar1[1] = uVar2;
  uVar2 = *(undefined8 *)(param_1 + 6);
  puVar1[2] = *(undefined8 *)(param_1 + 4);
  puVar1[3] = uVar2;
  return;
}

