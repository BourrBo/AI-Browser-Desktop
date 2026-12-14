// FUN_140037840 @ 140037840

undefined4 FUN_140037840(ulonglong *param_1)

{
  int *piVar1;
  bool bVar2;
  char cVar3;
  undefined4 uVar4;
  int iVar5;
  undefined8 uVar6;
  ulonglong uVar7;
  longlong *plVar8;
  byte bVar9;
  char *pcVar10;
  ulonglong *puVar11;
  
  plVar8 = (longlong *)param_1[1];
  uVar4 = 0xffffffff;
  if ((_iobuf *)param_1[0x8c] == (_iobuf *)0x0) {
    *(undefined1 *)(plVar8 + 6) = 1;
    *(undefined4 *)((longlong)plVar8 + 0x2c) = 0x16;
LAB_140037bb8:
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,plVar8);
  }
  else {
    bVar2 = __acrt_stdio_char_traits<char>::validate_stream_is_ansi_if_required
                      ((_iobuf *)param_1[0x8c]);
    if (bVar2) {
      pcVar10 = (char *)param_1[2];
      if (pcVar10 == (char *)0x0) {
        uVar7 = param_1[1];
        *(undefined1 *)(uVar7 + 0x30) = 1;
        *(undefined4 *)(uVar7 + 0x2c) = 0x16;
        FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,(longlong *)param_1[1]);
        uVar4 = 0xffffffff;
      }
      else {
        iVar5 = (int)param_1[0x8d] + 1;
        *(int *)(param_1 + 0x8d) = iVar5;
        while (iVar5 != 2) {
          *(undefined4 *)(param_1 + 9) = 0;
          *(undefined1 *)((longlong)param_1 + 0x24) = 0;
          cVar3 = *pcVar10;
          while( true ) {
            pcVar10 = pcVar10 + 1;
            param_1[2] = (ulonglong)pcVar10;
            *(char *)((longlong)param_1 + 0x39) = cVar3;
            if ((cVar3 == '\0') || ((int)param_1[4] < 0)) break;
            bVar9 = 0;
            if ((byte)(cVar3 - 0x20U) < 0x5b) {
              bVar9 = (&DAT_14005cfd1)[(ulonglong)((int)cVar3 - 0x20U & 0x7f) * 2];
            }
            bVar9 = (&DAT_14005cfd0)
                    [(ulonglong)((uint)*(byte *)((longlong)param_1 + 0x24) + (uint)bVar9 * 8 & 0x7f)
                     * 2];
            *(byte *)((longlong)param_1 + 0x24) = bVar9;
            if (7 < bVar9) {
LAB_140037ba5:
              uVar7 = param_1[1];
              *(undefined1 *)(uVar7 + 0x30) = 1;
              *(undefined4 *)(uVar7 + 0x2c) = 0x16;
              plVar8 = (longlong *)param_1[1];
              goto LAB_140037bb8;
            }
            if (bVar9 == 0) {
              plVar8 = (longlong *)param_1[1];
              *(undefined1 *)((longlong)param_1 + 0x4c) = 0;
              if ((char)plVar8[5] == '\0') {
                FUN_140039d50(plVar8);
              }
              bVar9 = *(byte *)((longlong)param_1 + 0x39);
              if ((-2 < (char)bVar9) &&
                 ((*(ushort *)(*(longlong *)plVar8[3] + (longlong)(char)bVar9 * 2) & 0x8000) != 0))
              {
                if ((((*(uint *)(param_1[0x8c] + 0x14) >> 0xc & 1) == 0) ||
                    (*(longlong *)(param_1[0x8c] + 8) != 0)) &&
                   (uVar7 = FUN_14003434c(bVar9,(FILE *)param_1[0x8c],param_1[1]), (int)uVar7 == -1)
                   ) {
                  *(undefined4 *)(param_1 + 4) = 0xffffffff;
                }
                else {
                  *(int *)(param_1 + 4) = (int)param_1[4] + 1;
                }
                bVar9 = *(byte *)param_1[2];
                param_1[2] = (ulonglong)((byte *)param_1[2] + 1);
                *(byte *)((longlong)param_1 + 0x39) = bVar9;
                if (bVar9 == 0) {
                  uVar7 = param_1[1];
                  *(undefined1 *)(uVar7 + 0x30) = 1;
                  *(undefined4 *)(uVar7 + 0x2c) = 0x16;
                  FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,
                                (longlong *)param_1[1]);
                  goto LAB_140037ba5;
                }
              }
              if ((((*(uint *)(param_1[0x8c] + 0x14) >> 0xc & 1) == 0) ||
                  (*(longlong *)(param_1[0x8c] + 8) != 0)) &&
                 (uVar7 = FUN_14003434c(bVar9,(FILE *)param_1[0x8c],param_1[1]), (int)uVar7 == -1))
              {
                *(undefined4 *)(param_1 + 4) = 0xffffffff;
              }
              else {
                *(int *)(param_1 + 4) = (int)param_1[4] + 1;
              }
            }
            else if (bVar9 == 1) {
              param_1[5] = 0;
              *(undefined1 *)(param_1 + 7) = 0;
              *(undefined4 *)(param_1 + 6) = 0xffffffff;
              *(undefined4 *)((longlong)param_1 + 0x34) = 0;
              *(undefined1 *)((longlong)param_1 + 0x4c) = 0;
            }
            else if (bVar9 == 2) {
              if (cVar3 == ' ') {
                *(uint *)(param_1 + 5) = (uint)param_1[5] | 2;
              }
              else if (cVar3 == '#') {
                *(uint *)(param_1 + 5) = (uint)param_1[5] | 0x20;
              }
              else if (cVar3 == '+') {
                *(uint *)(param_1 + 5) = (uint)param_1[5] | 1;
              }
              else if (cVar3 == '-') {
                *(uint *)(param_1 + 5) = (uint)param_1[5] | 4;
              }
              else if (cVar3 == '0') {
                *(uint *)(param_1 + 5) = (uint)param_1[5] | 8;
              }
            }
            else {
              if (bVar9 == 3) {
                if (cVar3 == '*') {
                  piVar1 = (int *)param_1[3];
                  param_1[3] = (ulonglong)(piVar1 + 2);
                  iVar5 = *piVar1;
                  *(int *)((longlong)param_1 + 0x2c) = iVar5;
                  if (iVar5 < 0) {
                    *(uint *)(param_1 + 5) = (uint)param_1[5] | 4;
                    *(int *)((longlong)param_1 + 0x2c) = -iVar5;
                  }
LAB_1400379e6:
                  cVar3 = '\x01';
                }
                else {
                  puVar11 = (ulonglong *)((longlong)param_1 + 0x2c);
LAB_140037990:
                  cVar3 = FUN_140037720((longlong)param_1,(uint *)puVar11);
                }
              }
              else {
                if (bVar9 == 4) {
                  *(undefined4 *)(param_1 + 6) = 0;
                  goto LAB_140037b42;
                }
                if (bVar9 == 5) {
                  if (cVar3 == '*') {
                    piVar1 = (int *)param_1[3];
                    param_1[3] = (ulonglong)(piVar1 + 2);
                    iVar5 = *piVar1;
                    if (iVar5 < 0) {
                      iVar5 = -1;
                    }
                    *(int *)(param_1 + 6) = iVar5;
                    goto LAB_1400379e6;
                  }
                  puVar11 = param_1 + 6;
                  goto LAB_140037990;
                }
                if (bVar9 == 6) {
                  uVar7 = FUN_140038234(param_1);
                  cVar3 = (char)uVar7;
                }
                else {
                  if (bVar9 != 7) {
                    return 0xffffffff;
                  }
                  uVar6 = FUN_1400386f4(param_1);
                  cVar3 = (char)uVar6;
                }
              }
              if (cVar3 == '\0') {
                return 0xffffffff;
              }
            }
LAB_140037b42:
            pcVar10 = (char *)param_1[2];
            cVar3 = *pcVar10;
          }
          *(int *)(param_1 + 0x8d) = (int)param_1[0x8d] + 1;
          iVar5 = (int)param_1[0x8d];
        }
        uVar4 = (undefined4)param_1[4];
      }
    }
  }
  return uVar4;
}

