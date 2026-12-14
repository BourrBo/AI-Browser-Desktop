// FUN_14001a564 @ 14001a564

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined1 (*) [32] FUN_14001a564(LPCWSTR param_1)

{
  LPCWSTR pWVar1;
  undefined1 (*pauVar2) [32];
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar3;
  LPVOID pvVar4;
  undefined1 (*pauVar5) [32];
  LPCWSTR pWVar6;
  undefined1 auStack_68 [32];
  undefined1 (*local_48) [32];
  LPVOID local_40 [3];
  ulonglong local_28;
  ulonglong local_20;
  
  local_20 = DAT_140071348 ^ (ulonglong)auStack_68;
  pauVar2 = (undefined1 (*) [32])FUN_140026798(0x68);
  pauVar5 = (undefined1 (*) [32])0x0;
  if (pauVar2 != (undefined1 (*) [32])0x0) {
    FUN_140028d10(pauVar2,0,0x68);
    *(undefined8 *)(*pauVar2 + 0x18) = 0xf;
    *(undefined8 *)(pauVar2[1] + 8) = 0;
    *(undefined8 *)(pauVar2[1] + 0x10) = 0;
    *(undefined8 *)(pauVar2[1] + 0x18) = 0;
    *(undefined8 *)pauVar2[2] = 0;
    *(undefined8 *)(pauVar2[2] + 8) = 0;
    *(undefined8 *)(pauVar2[2] + 0x10) = 0;
    *(undefined8 *)(pauVar2[2] + 0x18) = 0;
    *(undefined8 *)pauVar2[3] = 0;
    pauVar5 = pauVar2;
  }
  local_48 = pauVar5;
  pbVar3 = FUN_140024a6c((basic_string<char,std::char_traits<char>,std::allocator<char>_> *)local_40
                         ,param_1);
  FUN_140019df4((longlong *)pauVar5,(longlong *)pbVar3);
  if (0xf < local_28) {
    pvVar4 = local_40[0];
    if ((0xfff < local_28 + 1) &&
       (pvVar4 = *(LPVOID *)((longlong)local_40[0] + -8),
       0x1f < (ulonglong)((longlong)local_40[0] + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  pWVar6 = *(LPCWSTR *)(param_1 + 0x10);
  pWVar1 = *(LPCWSTR *)(param_1 + 0x14);
  do {
    if (pWVar6 == pWVar1) {
      pWVar6 = param_1 + 0x1c;
      if ((LPCWSTR)(pauVar5[1] + 0x18) != pWVar6) {
        FUN_140007d10((longlong *)(pauVar5[1] + 0x18),*(longlong **)pWVar6,
                      *(longlong *)(param_1 + 0x20) - *(longlong *)pWVar6 >> 5);
      }
      pWVar6 = param_1 + 0x28;
      if ((LPCWSTR)(pauVar5[2] + 0x10) != pWVar6) {
        FUN_140007d10((longlong *)(pauVar5[2] + 0x10),*(longlong **)pWVar6,
                      *(longlong *)(param_1 + 0x2c) - *(longlong *)pWVar6 >> 5);
      }
      return pauVar5;
    }
    pbVar3 = FUN_1400247ac((basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
                           local_40,pWVar6);
    FUN_140019540((longlong *)(pauVar5 + 1),(undefined8 *)pbVar3);
    if (0xf < local_28) {
      pvVar4 = local_40[0];
      if ((0xfff < local_28 + 1) &&
         (pvVar4 = *(LPVOID *)((longlong)local_40[0] + -8),
         0x1f < (ulonglong)((longlong)local_40[0] + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar4);
    }
    pWVar6 = pWVar6 + 0x10;
  } while( true );
}

