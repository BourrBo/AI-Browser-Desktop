// FUN_140005070 @ 140005070

uint FUN_140005070(undefined8 *param_1,ushort *param_2)

{
  ushort uVar1;
  ulonglong uVar2;
  ulonglong uVar3;
  uint uVar4;
  ulonglong uVar5;
  ushort *puVar6;
  undefined8 *puVar7;
  longlong lVar8;
  
  puVar6 = param_2;
  if (7 < *(ulonglong *)(param_2 + 0xc)) {
    puVar6 = *(ushort **)param_2;
  }
  puVar7 = param_1;
  if (7 < (ulonglong)param_1[3]) {
    puVar7 = (undefined8 *)*param_1;
  }
  uVar2 = *(ulonglong *)(param_2 + 8);
  uVar3 = param_1[2];
  uVar5 = uVar3;
  if (uVar2 < uVar3) {
    uVar5 = uVar2;
  }
  if (uVar5 != 0) {
    lVar8 = (longlong)puVar7 - (longlong)puVar6;
    do {
      uVar1 = *(ushort *)(lVar8 + (longlong)puVar6);
      if (uVar1 != *puVar6) {
        return (-(uint)(uVar1 < *puVar6) & 0xfffffffe) + 1;
      }
      puVar6 = puVar6 + 1;
      uVar5 = uVar5 - 1;
    } while (uVar5 != 0);
  }
  if (uVar3 < uVar2) {
    uVar4 = 0xffffffff;
  }
  else {
    uVar4 = (uint)(uVar2 < uVar3);
  }
  return uVar4;
}

