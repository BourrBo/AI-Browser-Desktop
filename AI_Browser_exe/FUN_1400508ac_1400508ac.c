// FUN_1400508ac @ 1400508ac

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_1400508ac(ulonglong param_1,byte *param_2,ulonglong param_3,uint *param_4,
                       longlong param_5)

{
  byte bVar1;
  ulonglong uVar2;
  uint uVar3;
  byte bVar4;
  ulonglong uVar5;
  byte *pbVar6;
  byte bVar7;
  ulonglong uVar8;
  uint *puVar9;
  uint *puVar10;
  undefined1 auStack_78 [24];
  uint auStack_60 [6];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStack_78;
  puVar9 = (uint *)&DAT_140074700;
  if (param_4 != (uint *)0x0) {
    puVar9 = param_4;
  }
  pbVar6 = &DAT_14005557d;
  if (param_2 != (byte *)0x0) {
    pbVar6 = param_2;
  }
  uVar2 = 1;
  if (param_2 != (byte *)0x0) {
    uVar2 = param_3;
  }
  puVar10 = (uint *)(-(ulonglong)(param_2 != (byte *)0x0) & param_1);
  if (uVar2 == 0) {
LAB_140050910:
    uVar2 = 0xfffffffffffffffe;
  }
  else {
    if (*(short *)((longlong)puVar9 + 6) == 0) {
      bVar4 = *pbVar6;
      pbVar6 = pbVar6 + 1;
      if (-1 < (char)bVar4) {
        if (puVar10 != (uint *)0x0) {
          *puVar10 = (uint)bVar4;
        }
        return (ulonglong)(bVar4 != 0);
      }
      if ((bVar4 & 0xe0) == 0xc0) {
        bVar7 = 2;
      }
      else if ((bVar4 & 0xf0) == 0xe0) {
        bVar7 = 3;
      }
      else {
        if ((bVar4 & 0xf8) != 0xf0) goto LAB_140050a5e;
        bVar7 = 4;
      }
      uVar3 = (1 << (7 - bVar7 & 0x1f)) - 1U & (uint)bVar4;
      bVar4 = bVar7;
LAB_1400509b4:
      uVar5 = (ulonglong)bVar4;
      uVar8 = (ulonglong)bVar4;
      if (uVar2 <= uVar5) {
        uVar8 = uVar2;
      }
      while ((ulonglong)((longlong)pbVar6 - (longlong)param_2) < uVar8) {
        bVar1 = *pbVar6;
        pbVar6 = pbVar6 + 1;
        if ((bVar1 & 0xc0) != 0x80) goto LAB_140050a5e;
        uVar3 = bVar1 & 0x3f | uVar3 << 6;
      }
      if (uVar8 < uVar5) {
        *(ushort *)(puVar9 + 1) = (ushort)bVar7;
        *(ushort *)((longlong)puVar9 + 6) = (ushort)(byte)(bVar4 - (char)uVar8);
        *puVar9 = uVar3;
        goto LAB_140050910;
      }
      if ((0x7ff < uVar3 - 0xd800) && (uVar3 < 0x110000)) {
        auStack_60[2] = 0x80;
        auStack_60[3] = 0x800;
        auStack_60[4] = 0x10000;
        if (auStack_60[bVar7] <= uVar3) {
          if (puVar10 != (uint *)0x0) {
            *puVar10 = uVar3;
          }
          uVar2 = FUN_14005135c(-(ulonglong)(uVar3 != 0) & uVar5,(undefined8 *)puVar9);
          return uVar2;
        }
      }
    }
    else {
      bVar7 = (byte)puVar9[1];
      uVar3 = *puVar9;
      bVar4 = *(byte *)((longlong)puVar9 + 6);
      if ((((byte)(bVar7 - 2) < 3) && (bVar4 != 0)) && (bVar4 < bVar7)) goto LAB_1400509b4;
    }
LAB_140050a5e:
    uVar2 = FUN_140051364((undefined8 *)puVar9,param_5);
  }
  return uVar2;
}

