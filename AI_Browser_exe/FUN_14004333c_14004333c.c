// FUN_14004333c @ 14004333c

int FUN_14004333c(uint param_1,wchar_t *param_2,uint param_3,longlong *param_4)

{
  wchar_t *pwVar1;
  char cVar2;
  wchar_t _WCh;
  int iVar3;
  undefined8 uVar4;
  byte bVar5;
  wchar_t wVar6;
  wint_t wVar7;
  BOOL BVar8;
  DWORD DVar9;
  int iVar10;
  ulonglong uVar11;
  undefined7 extraout_var;
  DWORD *pDVar12;
  DWORD DVar13;
  uint uVar14;
  longlong lVar15;
  wchar_t *pwVar16;
  undefined8 local_80;
  DWORD local_78;
  undefined8 local_70;
  DWORD local_60 [2];
  longlong local_58;
  
  DVar13 = 0;
  if (param_3 == 0) {
    return 0;
  }
  if (param_2 == (wchar_t *)0x0) {
LAB_14004336c:
    *(undefined1 *)(param_4 + 7) = 1;
    *(undefined4 *)((longlong)param_4 + 0x34) = 0;
    *(undefined1 *)(param_4 + 6) = 1;
    *(undefined4 *)((longlong)param_4 + 0x2c) = 0x16;
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,param_4);
    return -1;
  }
  uVar11 = (ulonglong)(param_1 & 0x3f);
  lVar15 = (longlong)(int)param_1 >> 6;
  cVar2 = *(char *)((&DAT_140074170)[lVar15] + 0x39 + uVar11 * 0x48);
  local_58 = lVar15;
  if (((byte)(cVar2 - 1U) < 2) && ((~param_3 & 1) == 0)) goto LAB_14004336c;
  if ((*(byte *)((&DAT_140074170)[lVar15] + 0x38 + uVar11 * 0x48) & 0x20) != 0) {
    thunk_FUN_140044a9c(param_1,(LARGE_INTEGER)0x0,2,(longlong)param_4);
  }
  local_70 = 0;
  bVar5 = FUN_14004d388(param_1);
  if (((int)CONCAT71(extraout_var,bVar5) == 0) ||
     (-1 < *(char *)((&DAT_140074170)[lVar15] + 0x38 + uVar11 * 0x48))) {
LAB_14004351f:
    if (-1 < *(char *)((&DAT_140074170)[lVar15] + 0x38 + uVar11 * 0x48)) {
      local_80 = 0;
      local_78 = 0;
      BVar8 = WriteFile(*(HANDLE *)((&DAT_140074170)[lVar15] + 0x28 + uVar11 * 0x48),param_2,param_3
                        ,(LPDWORD)((longlong)&local_80 + 4),(LPOVERLAPPED)0x0);
      DVar13 = local_78;
      uVar4 = local_80;
      if (BVar8 == 0) {
        DVar13 = GetLastError();
        local_80 = CONCAT44(local_80._4_4_,DVar13);
        DVar13 = local_78;
        uVar4 = local_80;
      }
      goto LAB_1400435c0;
    }
    uVar14 = (uint)param_2;
    if (cVar2 == '\0') {
      pDVar12 = (DWORD *)write_text_ansi_nolock((int)&local_80,(char *)(ulonglong)param_1,uVar14);
    }
    else if (cVar2 == '\x01') {
      pDVar12 = (DWORD *)write_text_utf8_nolock((int)&local_80,(char *)(ulonglong)param_1,uVar14);
    }
    else {
      DVar13 = 0;
      uVar4 = local_70;
      if (cVar2 != '\x02') goto LAB_1400435c0;
      pDVar12 = (DWORD *)write_text_utf16le_nolock((int)&local_80,(char *)(ulonglong)param_1,uVar14)
      ;
    }
  }
  else {
    if ((char)param_4[5] == '\0') {
      FUN_140039d50(param_4);
    }
    if (((*(longlong *)(param_4[3] + 0x138) == 0) &&
        (*(char *)((&DAT_140074170)[lVar15] + 0x39 + uVar11 * 0x48) == '\0')) ||
       (BVar8 = GetConsoleMode(*(HANDLE *)((&DAT_140074170)[lVar15] + 0x28 + uVar11 * 0x48),local_60
                              ), BVar8 == 0)) goto LAB_14004351f;
    if (cVar2 != '\0') {
      if ((cVar2 == '\x01') || (uVar4 = local_70, cVar2 == '\x02')) {
        pwVar1 = (wchar_t *)((longlong)param_2 + (ulonglong)param_3);
        local_80 = 0;
        lVar15 = local_58;
        uVar4 = local_80;
        if (param_2 < pwVar1) {
          local_80._4_4_ = 0;
          pwVar16 = param_2;
          iVar10 = local_80._4_4_;
          do {
            _WCh = *pwVar16;
            wVar6 = _putwch_nolock(_WCh);
            if (wVar6 != _WCh) {
LAB_1400434e3:
              DVar9 = GetLastError();
              local_80 = CONCAT44(local_80._4_4_,DVar9);
              lVar15 = local_58;
              uVar4 = local_80;
              break;
            }
            local_80 = CONCAT44(iVar10 + 2,(DWORD)local_80);
            iVar3 = iVar10 + 2;
            if (_WCh == L'\n') {
              wVar7 = _putwch_nolock(L'\r');
              if (wVar7 != 0xd) goto LAB_1400434e3;
              local_80 = CONCAT44(iVar10 + 3,(DWORD)local_80);
              DVar13 = DVar13 + 1;
              iVar3 = iVar10 + 3;
            }
            iVar10 = iVar3;
            pwVar16 = pwVar16 + 1;
            lVar15 = local_58;
            uVar4 = local_80;
          } while (pwVar16 < pwVar1);
        }
      }
      goto LAB_1400435c0;
    }
    pDVar12 = FUN_14004297c((DWORD *)&local_80,param_1,(byte *)param_2,(ulonglong)param_3,param_4);
  }
  DVar13 = pDVar12[2];
  uVar4 = *(undefined8 *)pDVar12;
LAB_1400435c0:
  local_70 = uVar4;
  iVar10 = (int)((ulonglong)local_70 >> 0x20);
  if (iVar10 != 0) {
    return iVar10 - DVar13;
  }
  if ((int)local_70 != 0) {
    if ((int)local_70 == 5) {
      *(undefined1 *)(param_4 + 6) = 1;
      *(undefined4 *)((longlong)param_4 + 0x2c) = 9;
      *(undefined1 *)(param_4 + 7) = 1;
      *(undefined4 *)((longlong)param_4 + 0x34) = 5;
      return -1;
    }
    FUN_14002fe60((int)local_70,(longlong)param_4);
    return -1;
  }
  if (((*(byte *)((&DAT_140074170)[lVar15] + 0x38 + uVar11 * 0x48) & 0x40) != 0) &&
     ((char)*param_2 == '\x1a')) {
    return 0;
  }
  *(undefined4 *)((longlong)param_4 + 0x34) = 0;
  *(undefined1 *)(param_4 + 6) = 1;
  *(undefined4 *)((longlong)param_4 + 0x2c) = 0x1c;
  *(undefined1 *)(param_4 + 7) = 1;
  return -1;
}

