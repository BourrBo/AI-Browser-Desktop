// FUN_14004452c @ 14004452c

int FUN_14004452c(uint param_1,LPWSTR param_2,uint param_3)

{
  WCHAR *pWVar1;
  byte *pbVar2;
  char cVar3;
  char cVar4;
  byte bVar5;
  BOOL BVar6;
  DWORD DVar7;
  ulong *puVar8;
  ulonglong uVar9;
  LPWSTR pWVar10;
  undefined7 extraout_var;
  LPWSTR pWVar11;
  WCHAR WVar12;
  uint uVar13;
  uint nNumberOfBytesToRead;
  int iVar14;
  ulonglong uVar15;
  longlong lVar16;
  LPWSTR lpBuffer;
  uint local_res20 [2];
  DWORD local_68 [2];
  HANDLE local_60;
  ulonglong local_58;
  ulonglong local_50;
  LPWSTR local_48;
  
  if (param_1 == 0xfffffffe) {
    puVar8 = __doserrno();
    *puVar8 = 0;
    puVar8 = __doserrno();
    *puVar8 = 9;
    return -1;
  }
  pWVar10 = (LPWSTR)0x0;
  iVar14 = 0;
  if ((-1 < (int)param_1) && (param_1 < DAT_140074570)) {
    uVar9 = (ulonglong)(param_1 & 0x3f);
    local_50 = 1;
    local_58 = (ulonglong)(longlong)(int)param_1 >> 6;
    lVar16 = (&DAT_140074170)[local_58];
    if ((*(byte *)(lVar16 + 0x38 + uVar9 * 0x48) & 1) != 0) {
      if (param_3 < 0x80000000) {
        if ((param_3 == 0) || ((*(byte *)(lVar16 + 0x38 + uVar9 * 0x48) & 2) != 0)) {
          return 0;
        }
        if (param_2 != (LPWSTR)0x0) {
          local_60 = *(HANDLE *)(lVar16 + 0x28 + uVar9 * 0x48);
          cVar3 = *(char *)(lVar16 + 0x39 + uVar9 * 0x48);
          if (cVar3 == '\x01') {
            if ((~(byte)param_3 & 1) == 0) goto LAB_140044626;
            uVar13 = param_3 >> 1;
            if (uVar13 < 4) {
              uVar13 = 4;
            }
            pWVar10 = _malloc_base((ulonglong)uVar13);
            FUN_1400403b4((LPVOID)0x0);
            FUN_1400403b4((LPVOID)0x0);
            if (pWVar10 != (LPWSTR)0x0) {
              lVar16 = FUN_140044bec(param_1,(LARGE_INTEGER)0x0,1);
              *(longlong *)((&DAT_140074170)[local_58] + 0x30 + uVar9 * 0x48) = lVar16;
              pWVar11 = pWVar10;
              goto LAB_1400446c8;
            }
            puVar8 = __doserrno();
            *puVar8 = 0xc;
            puVar8 = __doserrno();
            *puVar8 = 8;
          }
          else {
            pWVar11 = param_2;
            uVar13 = param_3;
            if ((cVar3 == '\x02') && ((~(byte)param_3 & 1) == 0)) {
LAB_140044626:
              puVar8 = __doserrno();
              *puVar8 = 0;
              puVar8 = __doserrno();
              *puVar8 = 0x16;
              FUN_14002d030();
            }
            else {
LAB_1400446c8:
              lpBuffer = pWVar11;
              nNumberOfBytesToRead = uVar13;
              if (((*(byte *)((&DAT_140074170)[local_58] + 0x38 + uVar9 * 0x48) & 0x48) != 0) &&
                 ((cVar4 = *(char *)((&DAT_140074170)[local_58] + 0x3a + uVar9 * 0x48),
                  cVar4 != '\n' && (uVar13 != 0)))) {
                *(char *)pWVar11 = cVar4;
                nNumberOfBytesToRead = uVar13 - 1;
                lpBuffer = (LPWSTR)((longlong)pWVar11 + 1);
                iVar14 = 1;
                *(undefined1 *)((&DAT_140074170)[local_58] + 0x3a + uVar9 * 0x48) = 10;
                if ((cVar3 != '\0') &&
                   ((cVar4 = *(char *)((&DAT_140074170)[local_58] + 0x3b + uVar9 * 0x48),
                    cVar4 != '\n' && (nNumberOfBytesToRead != 0)))) {
                  *(char *)lpBuffer = cVar4;
                  lpBuffer = pWVar11 + 1;
                  nNumberOfBytesToRead = uVar13 - 2;
                  *(undefined1 *)((&DAT_140074170)[local_58] + 0x3b + uVar9 * 0x48) = 10;
                  iVar14 = 2;
                  if ((cVar3 == '\x01') &&
                     ((cVar4 = *(char *)((&DAT_140074170)[local_58] + 0x3c + uVar9 * 0x48),
                      cVar4 != '\n' && (iVar14 = 2, nNumberOfBytesToRead != 0)))) {
                    *(char *)lpBuffer = cVar4;
                    iVar14 = 3;
                    lpBuffer = (LPWSTR)((longlong)pWVar11 + 3);
                    nNumberOfBytesToRead = uVar13 - 3;
                    *(undefined1 *)((&DAT_140074170)[local_58] + 0x3c + uVar9 * 0x48) = 10;
                  }
                }
              }
              local_48 = pWVar11;
              bVar5 = FUN_14004d388(param_1);
              if ((((int)CONCAT71(extraout_var,bVar5) == 0) ||
                  (-1 < *(char *)((&DAT_140074170)[local_58] + 0x38 + uVar9 * 0x48))) ||
                 (BVar6 = GetConsoleMode(local_60,local_68), BVar6 == 0)) {
                local_50 = local_50 & 0xffffffffffffff00;
LAB_1400447f3:
                BVar6 = ReadFile(local_60,lpBuffer,nNumberOfBytesToRead,local_res20,
                                 (LPOVERLAPPED)0x0);
                if ((BVar6 != 0) && (local_res20[0] <= param_3)) {
LAB_14004482e:
                  iVar14 = iVar14 + local_res20[0];
                  if (*(char *)((&DAT_140074170)[local_58] + 0x38 + uVar9 * 0x48) < '\0') {
                    if (cVar3 == '\x02') {
                      uVar15 = (ulonglong)(longlong)iVar14 >> 1;
                      if ((char)local_50 == '\0') {
                        iVar14 = FUN_140043f84(param_1,local_48,uVar15);
                      }
                      else {
                        pWVar1 = local_48;
                        for (pWVar11 = local_48; pWVar11 < local_48 + uVar15;
                            pWVar11 = (LPWSTR)((longlong)pWVar11 + lVar16)) {
                          WVar12 = *pWVar11;
                          if (WVar12 == L'\x1a') {
                            pbVar2 = (byte *)((&DAT_140074170)[local_58] + 0x38 + uVar9 * 0x48);
                            *pbVar2 = *pbVar2 | 2;
                            break;
                          }
                          if (((WVar12 == L'\r') && (pWVar11 + 1 < local_48 + uVar15)) &&
                             (pWVar11[1] == L'\n')) {
                            WVar12 = L'\n';
                            lVar16 = 4;
                          }
                          else {
                            lVar16 = 2;
                          }
                          *pWVar1 = WVar12;
                          pWVar1 = pWVar1 + 1;
                        }
                        iVar14 = (int)((longlong)pWVar1 - (longlong)local_48 >> 1) * 2;
                      }
                    }
                    else {
                      iVar14 = FUN_140044144(param_1,(byte *)lpBuffer,(longlong)iVar14,param_2,
                                             param_3 >> 1);
                    }
                  }
                  goto LAB_1400447d3;
                }
                DVar7 = GetLastError();
                if (DVar7 != 5) {
                  if (DVar7 == 0x6d) {
                    iVar14 = 0;
                    goto LAB_1400447d3;
                  }
                  goto LAB_1400447c9;
                }
                puVar8 = __doserrno();
                *puVar8 = 9;
                puVar8 = __doserrno();
                *puVar8 = 5;
              }
              else {
                if (cVar3 != '\x02') goto LAB_1400447f3;
                BVar6 = ReadConsoleW(local_60,lpBuffer,nNumberOfBytesToRead >> 1,local_res20,
                                     (PCONSOLE_READCONSOLE_CONTROL)0x0);
                if (BVar6 != 0) {
                  local_res20[0] = local_res20[0] * 2;
                  goto LAB_14004482e;
                }
                DVar7 = GetLastError();
LAB_1400447c9:
                FUN_14002fe18(DVar7);
              }
            }
          }
          iVar14 = -1;
LAB_1400447d3:
          FUN_1400403b4(pWVar10);
          return iVar14;
        }
      }
      puVar8 = __doserrno();
      *puVar8 = 0;
      puVar8 = __doserrno();
      *puVar8 = 0x16;
      goto LAB_140044959;
    }
  }
  puVar8 = __doserrno();
  *puVar8 = 0;
  puVar8 = __doserrno();
  *puVar8 = 9;
LAB_140044959:
  FUN_14002d030();
  return -1;
}

