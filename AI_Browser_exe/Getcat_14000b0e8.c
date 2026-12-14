// Getcat @ 14000b0e8

/* Library Function - Multiple Matches With Same Base Name
    public: static unsigned __int64 __cdecl std::numpunct<char>::_Getcat(class std::locale::facet
   const * __ptr64 * __ptr64,class std::locale const * __ptr64)
    public: static unsigned __int64 __cdecl std::numpunct<unsigned short>::_Getcat(class
   std::locale::facet const * __ptr64 * __ptr64,class std::locale const * __ptr64)
    public: static unsigned __int64 __cdecl std::numpunct<wchar_t>::_Getcat(class std::locale::facet
   const * __ptr64 * __ptr64,class std::locale const * __ptr64)
   
   Library: Visual Studio 2019 Release */

undefined8 Getcat(longlong *param_1,longlong param_2)

{
  longlong lVar1;
  undefined8 *puVar2;
  undefined8 uVar3;
  char *pcVar4;
  bool bVar5;
  _Locinfo local_88 [112];
  
  bVar5 = false;
  if ((param_1 != (longlong *)0x0) && (*param_1 == 0)) {
    puVar2 = (undefined8 *)FUN_140026798(0x30);
    if (puVar2 == (undefined8 *)0x0) {
      puVar2 = (undefined8 *)0x0;
    }
    else {
      lVar1 = *(longlong *)(param_2 + 8);
      if (lVar1 == 0) {
        pcVar4 = "";
      }
      else {
        pcVar4 = *(char **)(lVar1 + 0x28);
        if (pcVar4 == (char *)0x0) {
          pcVar4 = (char *)(lVar1 + 0x30);
        }
      }
      uVar3 = std::_Locinfo::_Locinfo(local_88,pcVar4);
      bVar5 = true;
      *(undefined4 *)(puVar2 + 1) = 0;
      *puVar2 = std::numpunct<unsigned_short>::vftable;
      FUN_14000dcc8((longlong)puVar2,uVar3,'\x01');
    }
    *param_1 = (longlong)puVar2;
    if (bVar5) {
      std::_Locinfo::~_Locinfo(local_88);
    }
  }
  return 4;
}

