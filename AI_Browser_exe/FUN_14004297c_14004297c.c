// FUN_14004297c @ 14004297c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

DWORD * FUN_14004297c(DWORD *param_1,uint param_2,byte *param_3,ulonglong param_4,longlong *param_5)

{
  char cVar1;
  byte bVar2;
  HANDLE hFile;
  int iVar3;
  BOOL BVar4;
  DWORD DVar5;
  ulonglong uVar6;
  char *pcVar7;
  ulonglong uVar8;
  uint uVar9;
  uint uVar10;
  longlong lVar11;
  undefined1 *puVar12;
  byte *pbVar13;
  ulonglong uVar14;
  ulonglong uVar15;
  longlong lVar16;
  ulonglong uVar17;
  undefined1 auStackY_108 [32];
  undefined2 local_c8 [2];
  WCHAR local_c4 [2];
  uint local_c0 [2];
  byte *local_b8;
  longlong *local_b0;
  uint local_a8 [2];
  UINT local_a0;
  int local_9c;
  byte *local_98;
  longlong local_90;
  uint local_88 [2];
  undefined8 *local_80;
  byte *local_78;
  HANDLE local_70;
  longlong local_68;
  undefined8 local_60;
  undefined8 local_58;
  byte local_50;
  byte local_4f;
  CHAR local_48 [8];
  ulonglong local_40;
  
  local_60 = 0xfffffffffffffffe;
  local_40 = DAT_140071348 ^ (ulonglong)auStackY_108;
  local_b0 = param_5;
  lVar16 = (longlong)(int)param_2 >> 6;
  uVar6 = (ulonglong)(param_2 & 0x3f);
  local_70 = *(HANDLE *)((&DAT_140074170)[lVar16] + 0x28 + uVar6 * 0x48);
  local_b8 = param_3 + (param_4 & 0xffffffff);
  local_98 = param_3;
  local_90 = lVar16;
  local_a0 = GetConsoleOutputCP();
  uVar14 = 0;
  if ((char)local_b0[5] == '\0') {
    FUN_140039d50(local_b0);
  }
  local_9c = *(int *)(local_b0[3] + 0xc);
  param_1[0] = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  uVar15 = uVar14;
  local_68 = lVar16;
  if (local_98 < param_3 + (param_4 & 0xffffffff)) {
    do {
      local_c8[0] = CONCAT11(local_c8[0]._1_1_,*param_3);
      local_c4[0] = L'\0';
      local_c4[1] = L'\0';
      uVar9 = 1;
      if (local_9c == 0xfde9) {
        pcVar7 = (char *)(uVar6 * 0x48 + 0x3e + (&DAT_140074170)[local_68]);
        uVar15 = uVar14;
        uVar17 = uVar14;
        do {
          uVar9 = (uint)uVar15;
          if (*pcVar7 == '\0') break;
          uVar9 = uVar9 + 1;
          uVar15 = (ulonglong)uVar9;
          uVar17 = uVar17 + 1;
          pcVar7 = pcVar7 + 1;
        } while ((longlong)uVar17 < 5);
        if ((longlong)uVar17 < 1) {
          cVar1 = (&DAT_140071770)[*param_3];
          iVar3 = cVar1 + 1;
          lVar16 = (longlong)local_b8 - (longlong)param_3;
          if (lVar16 < iVar3) {
            uVar15 = uVar14;
            if (0 < lVar16) {
              do {
                *(byte *)((&DAT_140074170)[local_90] + uVar14 + 0x3e + uVar6 * 0x48) =
                     param_3[uVar14];
                uVar9 = (int)uVar15 + 1;
                uVar14 = uVar14 + 1;
                uVar15 = (ulonglong)uVar9;
              } while ((int)uVar9 < lVar16);
            }
            param_1[1] = param_1[1] + (int)lVar16;
            return param_1;
          }
          local_a8[0] = 0;
          local_a8[1] = 0;
          uVar9 = (iVar3 == 4) + 1;
          local_78 = param_3;
          lVar16 = FUN_14004d42c((ushort *)local_c4,&local_78,(ulonglong)uVar9,local_a8,
                                 (longlong)local_b0);
          if (lVar16 == -1) {
            return param_1;
          }
          pbVar13 = param_3 + cVar1;
          lVar16 = local_90;
        }
        else {
          cVar1 = (&DAT_140071770)[*(byte *)((&DAT_140074170)[lVar16] + 0x3e + uVar6 * 0x48)];
          iVar3 = (cVar1 + 1) - uVar9;
          local_a8[0] = iVar3;
          lVar11 = (longlong)local_b8 - (longlong)param_3;
          uVar15 = (ulonglong)iVar3;
          if (lVar11 < (longlong)uVar15) {
            if (0 < lVar11) {
              uVar15 = uVar17;
              do {
                *(byte *)((&DAT_140074170)[lVar16] + uVar15 + 0x3e + uVar6 * 0x48) =
                     param_3[uVar15 - uVar17];
                uVar9 = (int)uVar14 + 1;
                uVar14 = (ulonglong)uVar9;
                uVar15 = uVar15 + 1;
              } while ((int)uVar9 < lVar11);
            }
            param_1[1] = param_1[1] + (int)lVar11;
            return param_1;
          }
          puVar12 = (undefined1 *)(uVar6 * 0x48 + 0x3e + (&DAT_140074170)[local_68]);
          uVar8 = uVar14;
          do {
            *(undefined1 *)((longlong)&local_58 + uVar8) = *puVar12;
            uVar8 = uVar8 + 1;
            puVar12 = puVar12 + 1;
          } while ((longlong)uVar8 < (longlong)uVar17);
          uVar8 = uVar14;
          if (0 < (longlong)uVar15) {
            FUN_140027850((undefined8 *)((longlong)&local_58 + uVar17),(undefined8 *)param_3,uVar15)
            ;
          }
          do {
            *(undefined1 *)((&DAT_140074170)[lVar16] + uVar8 + 0x3e + uVar6 * 0x48) = 0;
            uVar8 = uVar8 + 1;
          } while ((longlong)uVar8 < (longlong)uVar17);
          local_88[0] = 0;
          local_88[1] = 0;
          local_80 = &local_58;
          uVar9 = (cVar1 + 1 == 4) + 1;
          lVar11 = FUN_14004d42c((ushort *)local_c4,&local_80,(ulonglong)uVar9,local_88,
                                 (longlong)local_b0);
          if (lVar11 == -1) {
            return param_1;
          }
          pbVar13 = param_3 + (int)(local_a8[0] - 1);
        }
      }
      else {
        lVar11 = (&DAT_140074170)[lVar16];
        bVar2 = *(byte *)(lVar11 + 0x3d + uVar6 * 0x48);
        if ((bVar2 & 4) == 0) {
          if (*(short *)(*(longlong *)local_b0[3] + (ulonglong)*param_3 * 2) < 0) {
            pbVar13 = param_3 + 1;
            if (local_b8 <= pbVar13) {
              *(byte *)(lVar11 + 0x3e + uVar6 * 0x48) = *param_3;
              pbVar13 = (byte *)((&DAT_140074170)[lVar16] + 0x3d + uVar6 * 0x48);
              *pbVar13 = *pbVar13 | 4;
              param_1[1] = (int)uVar15 + 1;
              return param_1;
            }
            iVar3 = FUN_140045e5c(local_c4,param_3,2,local_b0);
            if (iVar3 == -1) {
              return param_1;
            }
            goto LAB_140042c72;
          }
          uVar15 = 1;
          pbVar13 = param_3;
        }
        else {
          local_50 = *(byte *)(lVar11 + 0x3e + uVar6 * 0x48);
          local_4f = *param_3;
          *(byte *)(lVar11 + 0x3d + uVar6 * 0x48) = bVar2 & 0xfb;
          uVar15 = 2;
          pbVar13 = &local_50;
        }
        iVar3 = FUN_140045e5c(local_c4,pbVar13,uVar15,local_b0);
        pbVar13 = param_3;
        if (iVar3 == -1) {
          return param_1;
        }
      }
LAB_140042c72:
      param_3 = pbVar13 + 1;
      uVar9 = FUN_140046dc0(local_a0,0,local_c4,uVar9,local_48,5,(LPBOOL)0x0,(LPBOOL)0x0);
      hFile = local_70;
      if (uVar9 == 0) {
        return param_1;
      }
      BVar4 = WriteFile(local_70,local_48,uVar9,local_c0,(LPOVERLAPPED)0x0);
      if (BVar4 == 0) {
LAB_140042dbf:
        DVar5 = GetLastError();
        *param_1 = DVar5;
        return param_1;
      }
      uVar10 = ((int)param_3 - (int)local_98) + param_1[2];
      param_1[1] = uVar10;
      if (local_c0[0] < uVar9) {
        return param_1;
      }
      if ((char)local_c8[0] == '\n') {
        local_c8[0] = 0xd;
        BVar4 = WriteFile(hFile,local_c8,1,local_c0,(LPOVERLAPPED)0x0);
        if (BVar4 == 0) goto LAB_140042dbf;
        if (local_c0[0] == 0) {
          return param_1;
        }
        param_1[2] = param_1[2] + 1;
        param_1[1] = param_1[1] + 1;
        uVar10 = param_1[1];
      }
      uVar15 = (ulonglong)uVar10;
    } while (param_3 < local_b8);
  }
  return param_1;
}

