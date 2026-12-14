// FUN_140043f84 @ 140043f84

int FUN_140043f84(uint param_1,short *param_2,longlong param_3)

{
  short *psVar1;
  short *psVar2;
  byte *pbVar3;
  byte bVar4;
  HANDLE hFile;
  BOOL BVar5;
  ulonglong uVar6;
  longlong lVar7;
  short sVar8;
  short *psVar9;
  short *psVar10;
  longlong lVar11;
  longlong lVar12;
  short local_res8 [4];
  short local_res10 [4];
  DWORD local_res18 [2];
  
  uVar6 = (ulonglong)(param_1 & 0x3f);
  lVar11 = (longlong)(int)param_1 >> 6;
  lVar12 = 0;
  lVar7 = (&DAT_140074170)[lVar11];
  hFile = *(HANDLE *)(lVar7 + 0x28 + uVar6 * 0x48);
  if ((param_3 == 0) || (*param_2 != 10)) {
    pbVar3 = (byte *)(lVar7 + 0x38 + uVar6 * 0x48);
    *pbVar3 = *pbVar3 & 0xfb;
  }
  else {
    pbVar3 = (byte *)(lVar7 + 0x38 + uVar6 * 0x48);
    *pbVar3 = *pbVar3 | 4;
  }
  psVar2 = param_2 + param_3;
  psVar10 = param_2;
  if (param_2 < psVar2) {
    psVar9 = param_2;
    do {
      sVar8 = *psVar9;
      if (sVar8 == 0x1a) {
        bVar4 = *(byte *)((&DAT_140074170)[lVar11] + 0x38 + uVar6 * 0x48);
        sVar8 = 0x1a;
        if ((bVar4 & 0x40) != 0) {
LAB_1400440ff:
          *psVar10 = sVar8;
          goto LAB_140044102;
        }
        *(byte *)((&DAT_140074170)[lVar11] + 0x38 + uVar6 * 0x48) = bVar4 | 2;
        break;
      }
      psVar1 = psVar9 + 1;
      if (sVar8 == 0xd) {
        if (psVar2 <= psVar1) {
          BVar5 = ReadFile(hFile,local_res8,2,local_res18,(LPOVERLAPPED)0x0);
          if ((BVar5 == 0) || (local_res18[0] == 0)) {
LAB_1400440fa:
            sVar8 = 0xd;
            goto LAB_1400440ff;
          }
          if ((*(byte *)((&DAT_140074170)[lVar11] + 0x38 + uVar6 * 0x48) & 0x48) == 0) {
            if ((local_res8[0] != 10) || (psVar10 != param_2)) {
              FUN_140044bec(param_1,(LARGE_INTEGER)0xfffffffffffffffe,1);
              if (local_res8[0] != 10) goto LAB_1400440fa;
              break;
            }
          }
          else if (local_res8[0] != 10) {
            local_res10[0] = local_res8[0];
            *psVar10 = 0xd;
            do {
              *(undefined1 *)((&DAT_140074170)[lVar11] + uVar6 * 0x48 + 0x3a + lVar12) =
                   *(undefined1 *)((longlong)local_res10 + lVar12);
              lVar12 = lVar12 + 1;
            } while (lVar12 < 2);
            *(undefined1 *)((&DAT_140074170)[lVar11] + 0x3c + uVar6 * 0x48) = 10;
LAB_140044102:
            psVar10 = psVar10 + 1;
            break;
          }
          *psVar10 = 10;
          goto LAB_140044102;
        }
        lVar7 = 2;
        if (*psVar1 == 10) {
          lVar7 = 4;
        }
        psVar9 = (short *)((longlong)psVar9 + lVar7);
        sVar8 = 10;
        if (*psVar1 != 10) {
          sVar8 = 0xd;
        }
        *psVar10 = sVar8;
      }
      else {
        *psVar10 = sVar8;
        psVar9 = psVar1;
      }
      psVar10 = psVar10 + 1;
    } while (psVar9 < psVar2);
  }
  return (int)((longlong)psVar10 - (longlong)param_2 >> 1) * 2;
}

