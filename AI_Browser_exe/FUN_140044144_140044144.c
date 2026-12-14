// FUN_140044144 @ 140044144

int FUN_140044144(uint param_1,byte *param_2,longlong param_3,LPWSTR param_4,int param_5)

{
  byte bVar1;
  HANDLE hFile;
  BOOL BVar2;
  DWORD DVar3;
  ulonglong uVar4;
  byte *pbVar5;
  ulong *puVar6;
  longlong lVar7;
  uint uVar8;
  ulonglong uVar9;
  int iVar10;
  int iVar11;
  byte *pbVar12;
  byte *pbVar13;
  longlong lVar14;
  char local_res8 [8];
  DWORD local_res10 [2];
  
  uVar4 = (ulonglong)(param_1 & 0x3f);
  lVar14 = (longlong)(int)param_1 >> 6;
  lVar7 = (&DAT_140074170)[lVar14];
  hFile = *(HANDLE *)(lVar7 + 0x28 + uVar4 * 0x48);
  if ((param_3 == 0) || (*param_2 != 10)) {
    pbVar12 = (byte *)(lVar7 + 0x38 + uVar4 * 0x48);
    *pbVar12 = *pbVar12 & 0xfb;
  }
  else {
    pbVar12 = (byte *)(lVar7 + 0x38 + uVar4 * 0x48);
    *pbVar12 = *pbVar12 | 4;
  }
  pbVar12 = param_2;
  pbVar13 = param_2;
  do {
    if (param_2 + param_3 <= pbVar13) {
LAB_1400442af:
      iVar10 = (int)pbVar12 - (int)param_2;
      if (iVar10 == 0) {
        return 0;
      }
      lVar7 = (&DAT_140074170)[lVar14];
      if (*(char *)(lVar7 + 0x39 + uVar4 * 0x48) != '\0') {
        pbVar12 = param_2 + iVar10;
        if ((char)pbVar12[-1] < '\0') {
          uVar9 = 1;
          for (pbVar12 = pbVar12 + -1;
              ((uVar8 = (uint)uVar9, (&DAT_140071770)[*pbVar12] == '\0' && (uVar8 < 5)) &&
              (param_2 <= pbVar12)); pbVar12 = pbVar12 + -1) {
            uVar9 = (ulonglong)(uVar8 + 1);
          }
          if ((&DAT_140071770)[*pbVar12] == '\0') {
            puVar6 = __doserrno();
            *puVar6 = 0x2a;
            return -1;
          }
          if ((int)(char)(&DAT_140071770)[*pbVar12] + 1U == uVar8) {
            pbVar12 = pbVar12 + uVar9;
          }
          else if ((*(byte *)(lVar7 + 0x38 + uVar4 * 0x48) & 0x48) == 0) {
            FUN_140044bec(param_1,(LARGE_INTEGER)(longlong)(int)-uVar8,1);
          }
          else {
            pbVar13 = pbVar12 + 1;
            *(byte *)(lVar7 + 0x3a + uVar4 * 0x48) = *pbVar12;
            if (1 < uVar8) {
              bVar1 = *pbVar13;
              pbVar13 = pbVar12 + 2;
              *(byte *)((&DAT_140074170)[lVar14] + 0x3b + uVar4 * 0x48) = bVar1;
            }
            if (uVar8 == 3) {
              bVar1 = *pbVar13;
              pbVar13 = pbVar13 + 1;
              *(byte *)((&DAT_140074170)[lVar14] + 0x3c + uVar4 * 0x48) = bVar1;
            }
            pbVar12 = pbVar13 + -uVar9;
          }
        }
        iVar11 = (int)pbVar12 - (int)param_2;
        iVar10 = FUN_140046d30(0xfde9,0,(LPCSTR)param_2,iVar11,param_4,param_5);
        if (iVar10 == 0) {
          DVar3 = GetLastError();
          FUN_14002fe18(DVar3);
          return -1;
        }
        *(byte *)((&DAT_140074170)[lVar14] + 0x3d + uVar4 * 0x48) =
             -(iVar10 != iVar11) & 2U |
             *(byte *)((&DAT_140074170)[lVar14] + 0x3d + uVar4 * 0x48) & 0xfd;
        return iVar10 * 2;
      }
      return iVar10;
    }
    bVar1 = *pbVar13;
    if (bVar1 == 0x1a) {
      bVar1 = *(byte *)((&DAT_140074170)[lVar14] + 0x38 + uVar4 * 0x48);
      if ((bVar1 & 0x40) != 0) {
        *pbVar12 = 0x1a;
        goto LAB_1400442ac;
      }
      *(byte *)((&DAT_140074170)[lVar14] + 0x38 + uVar4 * 0x48) = bVar1 | 2;
      goto LAB_1400442af;
    }
    pbVar5 = pbVar13 + 1;
    if (bVar1 == 0xd) {
      if (param_2 + param_3 <= pbVar5) {
        BVar2 = ReadFile(hFile,local_res8,1,local_res10,(LPOVERLAPPED)0x0);
        if ((BVar2 == 0) || (local_res10[0] == 0)) {
          *pbVar12 = 0xd;
        }
        else if ((*(byte *)((&DAT_140074170)[lVar14] + 0x38 + uVar4 * 0x48) & 0x48) == 0) {
          if ((local_res8[0] == '\n') && (pbVar12 == param_2)) goto LAB_140044242;
          FUN_140044bec(param_1,(LARGE_INTEGER)0xffffffffffffffff,1);
          if (local_res8[0] == '\n') goto LAB_1400442af;
          *pbVar12 = 0xd;
        }
        else if (local_res8[0] == '\n') {
LAB_140044242:
          *pbVar12 = 10;
        }
        else {
          *pbVar12 = 0xd;
          *(char *)((&DAT_140074170)[lVar14] + 0x3a + uVar4 * 0x48) = local_res8[0];
        }
LAB_1400442ac:
        pbVar12 = pbVar12 + 1;
        goto LAB_1400442af;
      }
      if (*pbVar5 == 10) {
        *pbVar12 = 10;
        lVar7 = 2;
      }
      else {
        *pbVar12 = 0xd;
        lVar7 = 1;
      }
      pbVar5 = pbVar13 + lVar7;
    }
    else {
      *pbVar12 = bVar1;
    }
    pbVar12 = pbVar12 + 1;
    pbVar13 = pbVar5;
  } while( true );
}

